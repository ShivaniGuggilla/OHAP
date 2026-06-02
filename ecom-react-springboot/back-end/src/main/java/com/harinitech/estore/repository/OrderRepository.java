package com.harinitech.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harinitech.estore.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
