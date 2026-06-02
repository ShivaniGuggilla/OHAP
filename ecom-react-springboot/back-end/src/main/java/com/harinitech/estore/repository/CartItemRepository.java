package com.harinitech.estore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harinitech.estore.model.CartItem;
import com.harinitech.estore.model.Product;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
  List<CartItem> findByProductId(Long productId);

  void deleteAllByCartId(Long cartId);
}
