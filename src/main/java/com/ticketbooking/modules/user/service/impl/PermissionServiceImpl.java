package com.ticketbooking.modules.user.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ticketbooking.modules.user.dto.request.PermissionRequest;
import com.ticketbooking.modules.user.dto.response.PermissionResponse;
import com.ticketbooking.modules.user.entity.Permission;
import com.ticketbooking.modules.user.mapper.PermissionMapper;
import com.ticketbooking.modules.user.repository.PermissionRepository;
import com.ticketbooking.modules.user.service.PermissionService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionServiceImpl implements PermissionService {

    PermissionRepository permissionRepository;

    PermissionMapper permissionMapper;

    @Override
    public PermissionResponse createPermission(PermissionRequest request) {
        Permission permission = permissionMapper.toPermission(request);
        permissionRepository.save(permission);
        return permissionMapper.toPermissionResponse(permission);
    }

    @Override
    public List<PermissionResponse> getAllPermission() {
        return permissionRepository.findAll().stream().map(permission -> {
            return permissionMapper.toPermissionResponse(permission);
        }).collect(Collectors.toList());
    }

    @Override
    public void deletePermission(String name) {
        Permission permission = permissionRepository.findById(name).orElseThrow();
        permissionRepository.delete(permission);
    }
}
