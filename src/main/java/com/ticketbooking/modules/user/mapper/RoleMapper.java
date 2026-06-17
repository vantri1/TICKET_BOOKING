package com.ticketbooking.modules.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ticketbooking.modules.user.dto.request.RoleRequest;
import com.ticketbooking.modules.user.dto.response.RoleResponse;
import com.ticketbooking.modules.user.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
