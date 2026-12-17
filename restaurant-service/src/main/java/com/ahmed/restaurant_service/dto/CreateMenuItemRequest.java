package com.ahmed.restaurant_service.dto;

import com.ahmed.restaurant_service.MenuItem;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * DTO for {@link MenuItem}
 */
public record CreateMenuItemRequest(
        @Size(min = 3, max = 150) @NotBlank(message = "Name is required")
        String name,
        @NotNull(message = "Price is required") @Digits(integer = 9, fraction = 3) @Positive
        BigDecimal price,
        String description
)
{ }