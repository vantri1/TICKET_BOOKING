package com.ticketbooking.modules.user.service.impl;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.user.dto.request.UserCreationRequest;
import com.ticketbooking.modules.user.dto.request.UserUpdateRequest;
import com.ticketbooking.modules.user.dto.response.UserResponse;
import com.ticketbooking.modules.user.entity.Role;
import com.ticketbooking.modules.user.entity.User;
import com.ticketbooking.modules.user.mapper.UserMapper;
import com.ticketbooking.modules.user.repository.RoleRepository;
import com.ticketbooking.modules.user.repository.UserRepository;
import com.ticketbooking.modules.user.service.UserService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {

    UserRepository userRepository;

    RoleRepository roleRepository;

    UserMapper userMapper;

    PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponse createUser(UserCreationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(ErrorCode.EMAIL_ALREADY_EXISTS);
        }

        User user = userMapper.toUser(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Set<Role> roles = new HashSet<>();
        roles.add(roleRepository.findById("USER")
                .orElseThrow(() -> new BusinessException(ErrorCode.ROLE_NOT_FOUND)));

        user.setRoles(roles);
        user.setStatus("ACTIVE");
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);

        UserResponse userResponse = userMapper.toUserResponse(user);
        return userResponse;
    }

    @Override
    @Transactional
    public UserResponse updateUser(String id, UserUpdateRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        if (userRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new BusinessException(ErrorCode.EMAIL_ALREADY_EXISTS);
        }
        userMapper.updateUser(user, request);

        var roles = roleRepository.findAllById(request.getRoles());

        user.setRoles(new HashSet<>(roles));
        user.setUpdatedAt(LocalDateTime.now());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        UserResponse userResponse = userMapper.toUserResponse(user);
        return userResponse;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUser() {
        return userRepository.findAll().stream().map(user -> {
            UserResponse userResponse = userMapper.toUserResponse(user);
            return userResponse;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        UserResponse userResponse = userMapper.toUserResponse(user);
        return userResponse;
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getMyInfo(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        UserResponse userResponse = userMapper.toUserResponse(user);
        return userResponse;
    }

    @Override
    @Transactional
    public void deleteUser(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        userRepository.delete(user);
    }
}
