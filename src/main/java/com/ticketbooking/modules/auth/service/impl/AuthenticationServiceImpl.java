package com.ticketbooking.modules.auth.service.impl;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.StringJoiner;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.auth.dto.request.AuthenticationRequest;
import com.ticketbooking.modules.auth.dto.request.IntrospectRequest;
import com.ticketbooking.modules.auth.dto.request.LogoutRequest;
import com.ticketbooking.modules.auth.dto.response.AuthenticationResponse;
import com.ticketbooking.modules.auth.dto.response.IntrospectionResponse;
import com.ticketbooking.modules.auth.entity.InvalidatedToken;
import com.ticketbooking.modules.auth.entity.RefreshToken;
import com.ticketbooking.modules.auth.repository.InvalidatedTokenRepository;
import com.ticketbooking.modules.auth.repository.RefreshTokenRepository;
import com.ticketbooking.modules.auth.service.AuthenticationService;
import com.ticketbooking.modules.user.entity.User;
import com.ticketbooking.modules.user.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {

    UserRepository userRepository;

    InvalidatedTokenRepository invalidatedTokenRepository;

    RefreshTokenRepository refreshTokenRepository;

    PasswordEncoder passwordEncoder;

    @NonFinal
    @Value("${jwt.signer-key}")
    protected String SIGNER_KEY;

    @NonFinal
    @Value("${jwt.access-token-expiration}")
    protected long ACCESS_TOKEN_EXPIRATION;

    @NonFinal
    @Value("${jwt.refresh-token-expiration}")
    protected long REFRESH_TOKEN_EXPIRATION;

    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException(ErrorCode.EMAIL_NOT_FOUND));

        boolean authenticated = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!authenticated)
            throw new BusinessException(ErrorCode.USERNAME_OR_PASSWORD_INVALID);

        String accessToken = generateToken(user);

        String refreshTokenId = createRefreshToken(user);

        return AuthenticationResponse
                .builder()
                .isAuthenticated(authenticated)
                .accessToken(accessToken)
                .refreshToken(refreshTokenId)
                .build();
    }

    @Override
    public IntrospectionResponse introspect(IntrospectRequest request) {
        var token = request.getToken();
        boolean isValid = true;

        try {
            verifyToken(token);
        } catch (BusinessException e) {
            isValid = false;
        }

        return IntrospectionResponse.builder()
                .isValid(isValid)
                .build();
    }

    @Override
    public void logout(LogoutRequest request) {
        JWTClaimsSet claims = verifyToken(request.getToken());
        String jit = claims.getJWTID();
        Date expityDate = claims.getExpirationTime();

        InvalidatedToken invalidatedToken = InvalidatedToken.builder()
                .id(jit)
                .expiryTime(expityDate)
                .build();

        invalidatedTokenRepository.save(invalidatedToken);
    }

    @Override
    public AuthenticationResponse refresh(String refreshTokenId) {
        // 1. Tìm refresh token trong DB
        RefreshToken refreshToken = refreshTokenRepository.findByTokenIdAndRevokedFalse(refreshTokenId)
                .orElseThrow(() -> new BusinessException(ErrorCode.UNAUTHENTICATED));
        // 2. Check hết hạn chưa
        if (refreshToken.getExpiryTime().before(new Date()))
            throw new BusinessException(ErrorCode.UNAUTHENTICATED);
        // 3. Revoke refresh token cũ (Refresh Token Rotation)
        // Tại sao? Nếu hacker đánh cắp refresh token cũ, nó đã bị vô hiệu
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);
        // 4. Tạo access token mới + refresh token mới
        User user = refreshToken.getUser();
        String newAccessToken = generateToken(user);
        String newRefreshTokenId = createRefreshToken(user);
        return AuthenticationResponse.builder()
                .isAuthenticated(true)
                .accessToken(newAccessToken)
                .refreshToken(newRefreshTokenId)
                .build();
    }

    private String createRefreshToken(User user) {
        RefreshToken refreshToken = RefreshToken.builder()
                .tokenId(UUID.randomUUID().toString())
                .user(user)
                .expiryTime(new Date(
                        Instant.now().plus(REFRESH_TOKEN_EXPIRATION, ChronoUnit.SECONDS).toEpochMilli()))
                .revoked(false)
                .build();
        refreshTokenRepository.save(refreshToken);
        return refreshToken.getTokenId();
    }

    private JWTClaimsSet verifyToken(String token) {

        try {

            JWSVerifier jwsVerifier = new MACVerifier(SIGNER_KEY.getBytes());

            SignedJWT signedJWT = SignedJWT.parse(token);

            Date expityTime = signedJWT.getJWTClaimsSet().getExpirationTime();

            boolean verified = signedJWT.verify(jwsVerifier);

            if (!(verified && expityTime.after(new Date())))
                throw new BusinessException(ErrorCode.UNAUTHENTICATED);

            if (invalidatedTokenRepository.existsById(signedJWT.getJWTClaimsSet().getJWTID()))
                throw new BusinessException(ErrorCode.UNAUTHENTICATED);

            return signedJWT.getJWTClaimsSet();

        } catch (JOSEException | ParseException e) {
            log.error("Failed to verify token", e);
            throw new BusinessException(ErrorCode.UNAUTHENTICATED);
        }
    }

    private String generateToken(User user) {
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);

        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getEmail())
                .issuer("ticketbooking.com")
                .issueTime(new Date())
                .expirationTime(new Date(
                        Instant.now().plus(ACCESS_TOKEN_EXPIRATION, ChronoUnit.SECONDS).toEpochMilli()))
                .jwtID(UUID.randomUUID().toString())
                .claim("scope", buildScope(user))
                .claim("userId", user.getId())
                .build();

        Payload payload = new Payload(jwtClaimsSet.toJSONObject());

        JWSObject jwsObject = new JWSObject(header, payload);

        try {
            jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            log.error("Failed to generate token", e);
            throw new RuntimeException(e);
        }
    }

    private String buildScope(User user) {
        StringJoiner stringJoiner = new StringJoiner(" ");
        if (!CollectionUtils.isEmpty(user.getRoles()))
            user.getRoles().forEach(role -> {
                stringJoiner.add("ROLE_" + role.getName());
                if (!CollectionUtils.isEmpty(role.getPermissions()))
                    role.getPermissions().forEach(perm -> stringJoiner.add(perm.getName()));
            });
        return stringJoiner.toString();
    }
}
