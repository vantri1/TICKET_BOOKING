package com.ticketbooking.modules.auth.controller;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.common.response.ApiResponse;
import com.ticketbooking.modules.auth.dto.request.AuthenticationRequest;
import com.ticketbooking.modules.auth.dto.request.IntrospectRequest;
import com.ticketbooking.modules.auth.dto.request.LogoutRequest;
import com.ticketbooking.modules.auth.dto.request.RegisterRequest;
import com.ticketbooking.modules.auth.dto.response.AuthenticationResponse;
import com.ticketbooking.modules.auth.dto.response.IntrospectionResponse;
import com.ticketbooking.modules.auth.service.AuthenticationService;
import com.ticketbooking.modules.user.dto.response.UserResponse;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {

    AuthenticationService authenticationService;

    @NonFinal
    @Value("${jwt.refresh-token-expiration}")
    long refreshTokenExpiration;

    @PostMapping("/register")
    ApiResponse<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.<UserResponse>builder()
                .result(authenticationService.register(request))
                .build();
    }

    @PostMapping("/login")
    ApiResponse<AuthenticationResponse> login(@Valid @RequestBody AuthenticationRequest request,
            HttpServletResponse response) {
        AuthenticationResponse authResponse = authenticationService.authenticate(request);

        addRefreshTokenCookie(response, authResponse.getRefreshToken());

        return ApiResponse.<AuthenticationResponse>builder()
                .result(authResponse)
                .build();
    }

    @PostMapping("/introspect")
    ApiResponse<IntrospectionResponse> introspect(@Valid @RequestBody IntrospectRequest request) {
        return ApiResponse.<IntrospectionResponse>builder()
                .result(authenticationService.introspect(request))
                .build();
    }

    @PostMapping("/logout")
    ApiResponse<Void> logout(@RequestBody LogoutRequest request, HttpServletResponse response) {
        authenticationService.logout(request);
        clearRefreshTokenCookie(response);
        return ApiResponse.<Void>builder()
                .build();
    }

    @PostMapping("/refresh")
    ApiResponse<AuthenticationResponse> refresh(
            @CookieValue(name = "refreshToken", required = false) String refreshTokenId, // ← lấy từ cookie
            HttpServletResponse response) {

        if (Objects.isNull(refreshTokenId))
            throw new BusinessException(ErrorCode.UNAUTHENTICATED);

        AuthenticationResponse authResponse = authenticationService.refresh(refreshTokenId);
        // Set refresh token MỚI vào cookie (rotation)
        addRefreshTokenCookie(response, authResponse.getRefreshToken());
        return ApiResponse.<AuthenticationResponse>builder()
                .result(authResponse)
                .build();
    }

    private void addRefreshTokenCookie(HttpServletResponse response, String refreshToken) {
        ResponseCookie cookie = ResponseCookie.from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(true)
                .path("/auth")
                .maxAge(refreshTokenExpiration)
                .sameSite("Strict")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    private void clearRefreshTokenCookie(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(true)
                .path("/auth")
                .maxAge(0) // 0 = xóa cookie
                .sameSite("Strict")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}
