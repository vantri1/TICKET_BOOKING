package com.ticketbooking.modules.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ticketbooking.modules.user.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {

}
