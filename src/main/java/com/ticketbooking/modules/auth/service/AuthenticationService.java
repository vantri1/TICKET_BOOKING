package com.ticketbooking.modules.auth.service;

import com.ticketbooking.modules.auth.dto.request.AuthenticationRequest;
import com.ticketbooking.modules.auth.dto.request.IntrospectRequest;
import com.ticketbooking.modules.auth.dto.request.LogoutRequest;
import com.ticketbooking.modules.auth.dto.request.RegisterRequest;
import com.ticketbooking.modules.auth.dto.response.AuthenticationResponse;
import com.ticketbooking.modules.auth.dto.response.IntrospectionResponse;
import com.ticketbooking.modules.user.dto.response.UserResponse;

public interface AuthenticationService {
    UserResponse register(RegisterRequest request);

    AuthenticationResponse authenticate(AuthenticationRequest request);

    IntrospectionResponse introspect(IntrospectRequest request);

    void logout(LogoutRequest request);

    AuthenticationResponse refresh(String refreshTokenId);

    boolean isTokenRevoked(String token);
}
