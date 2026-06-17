package com.ticketbooking.modules.user.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ticketbooking.modules.user.dto.request.RoleRequest;
import com.ticketbooking.modules.user.dto.response.RoleResponse;
import com.ticketbooking.modules.user.entity.Role;
import com.ticketbooking.modules.user.mapper.RoleMapper;
import com.ticketbooking.modules.user.repository.PermissionRepository;
import com.ticketbooking.modules.user.repository.RoleRepository;
import com.ticketbooking.modules.user.service.RoleService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleServiceImpl implements RoleService {

    RoleRepository roleRepository;

    PermissionRepository permissionRepository;

    RoleMapper roleMapper;

    @Override
    public RoleResponse createRole(RoleRequest request) {
        Role role = roleMapper.toRole(request);
        var permissions = permissionRepository.findAllById(request.getPermissions());
        role.setPermissions(new HashSet<>(permissions));
        roleRepository.save(role);
        return roleMapper.toRoleResponse(role);
    }

    @Override
    public List<RoleResponse> getAllRole() {
        return roleRepository.findAll().stream().map(role -> {
            return roleMapper.toRoleResponse(role);
        }).collect(Collectors.toList());
    }

    @Override
    public void deleteRole(String name) {
        Role role = roleRepository.findById(name).orElseThrow();
        roleRepository.delete(role);
    }
}
