package com.ticketbooking.modules.user.service;

import java.util.List;

import com.ticketbooking.modules.user.dto.request.UserCreationRequest;
import com.ticketbooking.modules.user.dto.request.UserUpdateRequest;
import com.ticketbooking.modules.user.dto.response.UserResponse;

public interface UserService {
    UserResponse createUser(UserCreationRequest request);

    UserResponse updateUser(String id, UserUpdateRequest request);

    List<UserResponse> getAllUser();

    UserResponse getUserById(String id);

    UserResponse getMyInfo(String userId);

    void deleteUser(String id);
}
