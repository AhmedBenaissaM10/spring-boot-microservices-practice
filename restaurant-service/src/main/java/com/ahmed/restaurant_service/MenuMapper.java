package com.ahmed.restaurant_service;

public class MenuMapper {
    private MenuMapper() {
    }

    public static MenuItemResponse toResponse(MenuItem menuItem) {
        return new MenuItemResponse(
                menuItem.getId(),
                menuItem.getName(),
                menuItem.getDescription(),
                menuItem.getPrice(),
                menuItem.isAvailable()
        );
    }
    public static MenuItem toEntity(CreateMenuItemRequest request) {
        return new MenuItem(
                request.name(),
                request.description(),
                request.price()
        );
    }
}
