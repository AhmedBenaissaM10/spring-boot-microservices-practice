package com.ahmed.restaurant_service;

import com.ahmed.restaurant_service.common.exception.ResourceNotFoundException;

public class MenuItemNotFoundException extends ResourceNotFoundException {
    public MenuItemNotFoundException(long id) {
        super("Menu item", id);
    }
}
