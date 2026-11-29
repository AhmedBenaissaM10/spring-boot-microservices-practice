package com.ahmed.orderservice.dto;

import com.ahmed.orderservice.OrderStatus;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * DTO for {@link com.ahmed.orderservice.Order}
 */
public record OrderResponse(
        Long id,
        Long menuItemId,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice,
        OrderStatus status
) { }