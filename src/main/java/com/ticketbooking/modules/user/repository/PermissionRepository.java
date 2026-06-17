package com.ticketbooking.modules.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ticketbooking.modules.user.entity.Permission;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, String> {

}
