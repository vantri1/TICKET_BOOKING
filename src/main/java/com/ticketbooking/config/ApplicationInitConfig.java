package com.ticketbooking.config;

import java.util.HashSet;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.user.entity.Role;
import com.ticketbooking.modules.user.entity.User;
import com.ticketbooking.modules.user.repository.RoleRepository;
import com.ticketbooking.modules.user.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationInitConfig {

    PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository, RoleRepository roleRepository) {
        HashSet<Role> roles = new HashSet<>();
        roles.add(roleRepository.findById("ADMIN").orElseThrow(() -> new BusinessException(ErrorCode.ROLE_NOT_FOUND)));
        return args -> {
            if (userRepository.findByEmail("admin@gmail.com").isEmpty()) {
                User user = User.builder()
                        .email("admin@gmail.com")
                        .password(passwordEncoder.encode("admin"))
                        .roles(roles)
                        .build();

                userRepository.save(user);
            }
        };
    }

}
