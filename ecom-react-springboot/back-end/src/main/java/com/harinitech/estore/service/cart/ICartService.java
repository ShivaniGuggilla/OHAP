package com.harinitech.estore.service.cart;

import java.math.BigDecimal;

import com.harinitech.estore.dtos.CartDto;
import com.harinitech.estore.model.Cart;
import com.harinitech.estore.model.User;

public interface ICartService {
    Cart getCart(Long cartId);

    Cart getCartByUserId(Long userId);

    void clearCart(Long cartId);

    Cart initializeNewCartForUser(User user);

    BigDecimal getTotalPrice(Long cartId);

    CartDto convertToDto(Cart cart);
}
