package com.harinitech.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harinitech.estore.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String userRole);
}
