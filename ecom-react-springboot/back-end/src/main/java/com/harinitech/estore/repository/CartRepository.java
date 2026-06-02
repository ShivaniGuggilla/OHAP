package com.harinitech.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harinitech.estore.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUserId(Long userId);
}
