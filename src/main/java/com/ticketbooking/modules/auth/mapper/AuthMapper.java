package com.ticketbooking.modules.auth.mapper;

import org.mapstruct.Mapper;

import com.ticketbooking.modules.auth.dto.request.RegisterRequest;
import com.ticketbooking.modules.user.dto.request.UserCreationRequest;

@Mapper(componentModel = "spring")
public interface AuthMapper {
    UserCreationRequest toUserCreationRequest(RegisterRequest request);
}
