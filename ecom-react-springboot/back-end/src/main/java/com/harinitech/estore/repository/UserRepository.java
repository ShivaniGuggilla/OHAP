package com.harinitech.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harinitech.estore.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);

    User findByEmail(String email);
}
