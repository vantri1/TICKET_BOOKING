package com.ticketbooking.modules.user.service;

import java.util.List;

import com.ticketbooking.modules.user.dto.request.PermissionRequest;
import com.ticketbooking.modules.user.dto.response.PermissionResponse;

public interface PermissionService {

    PermissionResponse createPermission(PermissionRequest request);

    List<PermissionResponse> getAllPermission();

    void deletePermission(String name);
}
