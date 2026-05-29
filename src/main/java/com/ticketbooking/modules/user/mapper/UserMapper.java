package com.ticketbooking.modules.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.ticketbooking.modules.user.dto.request.UserCreationRequest;
import com.ticketbooking.modules.user.dto.request.UserUpdateRequest;
import com.ticketbooking.modules.user.entity.User;
import com.ticketbooking.modules.user.dto.response.UserResponse;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);

    UserResponse toUserResponse(User user);

    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
