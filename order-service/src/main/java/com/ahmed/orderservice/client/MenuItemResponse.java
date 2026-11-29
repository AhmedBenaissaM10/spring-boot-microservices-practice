package com.ahmed.orderservice.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MenuItemResponse(
        Long id,
        BigDecimal price,
        boolean available
) { }