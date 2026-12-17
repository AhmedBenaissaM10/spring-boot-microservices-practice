package com.ahmed.restaurant_service;

import com.ahmed.restaurant_service.common.dto.ApiResponse;
import com.ahmed.restaurant_service.dto.CreateMenuItemRequest;
import com.ahmed.restaurant_service.dto.MenuItemResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
@RequiredArgsConstructor
public class MenuItemController {
    private final MenuItemService menuItemService;
    @PostMapping
    public ApiResponse<MenuItemResponse> createMenuItem(@Valid @RequestBody CreateMenuItemRequest request) {
        MenuItemResponse response = menuItemService.createMenuItem(request);
        return ApiResponse.created(response);
    }
    @GetMapping("/{id}")
    public ApiResponse<MenuItemResponse> getMenuItemById(@PathVariable Long id) {
        MenuItemResponse response = menuItemService.getMenuItemById(id);
        return ApiResponse.ok(response);
    }
    @GetMapping
    public ApiResponse<List<MenuItemResponse>> getAllMenuItems() {
        List<MenuItemResponse> responses = menuItemService.getAllMenuItems();
        return ApiResponse.ok(responses);
    }
}
