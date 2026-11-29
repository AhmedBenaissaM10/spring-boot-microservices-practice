package com.ahmed.orderservice.dto;

import com.ahmed.orderservice.Order;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;



/**
 * DTO for {@link Order}
 */
public record CreateOrderRequest(
        @NotNull(message = "MenuItem Id is required") @Positive Long menuItemId,
        @NotNull @Min(1) @Max(100) Integer quantity)
{}