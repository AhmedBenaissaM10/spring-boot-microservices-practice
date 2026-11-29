package com.ahmed.restaurant_service;

import java.math.BigDecimal;

/**
 * DTO for {@link MenuItem}
 */
public record MenuItemResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        boolean available
) { }