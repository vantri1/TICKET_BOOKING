package com.ticketbooking.modules.user.mapper;

import org.mapstruct.Mapper;

import com.ticketbooking.modules.user.dto.request.PermissionRequest;
import com.ticketbooking.modules.user.dto.response.PermissionResponse;
import com.ticketbooking.modules.user.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);

}
