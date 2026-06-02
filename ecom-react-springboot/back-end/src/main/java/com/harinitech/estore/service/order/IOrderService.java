package com.harinitech.estore.service.order;

import java.util.List;

import com.harinitech.estore.dtos.OrderDto;
import com.harinitech.estore.model.Order;

public interface IOrderService {
    Order placeOrder(Long userId);
    List<OrderDto> getUserOrders(Long userId);

    OrderDto convertToDto(Order order);
}
