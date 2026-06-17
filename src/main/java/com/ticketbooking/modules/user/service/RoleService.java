package com.ticketbooking.modules.user.service;

import java.util.List;

import com.ticketbooking.modules.user.dto.request.RoleRequest;
import com.ticketbooking.modules.user.dto.response.RoleResponse;

public interface RoleService {
    RoleResponse createRole(RoleRequest request);

    List<RoleResponse> getAllRole();

    void deleteRole(String name);
}
