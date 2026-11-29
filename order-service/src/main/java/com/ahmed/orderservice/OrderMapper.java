package com.ahmed.orderservice;

import com.ahmed.orderservice.dto.CreateOrderRequest;
import com.ahmed.orderservice.dto.OrderResponse;
import com.ahmed.orderservice.Order;

public class OrderMapper {
    private OrderMapper() {
        /* This utility class should not be instantiated */
    }


    public static OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getMenuItemId(),
                order.getQuantity(),
                order.getUnitPrice(),
                order.getTotalPrice(),
                order.getStatus()
        );
    }
}
