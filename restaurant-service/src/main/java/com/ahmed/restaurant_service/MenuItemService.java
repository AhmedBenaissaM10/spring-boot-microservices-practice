package com.ahmed.restaurant_service;

import com.ahmed.restaurant_service.dto.CreateMenuItemRequest;
import com.ahmed.restaurant_service.dto.MenuItemResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {
    private final MenuItemRepository menuItemRepository;

    public MenuItemResponse createMenuItem(CreateMenuItemRequest request) {
        MenuItem menuItem = MenuMapper.toEntity(request);
        MenuItem savedMenuItem = menuItemRepository.save(menuItem);
        return MenuMapper.toResponse(savedMenuItem);
    }
    public MenuItemResponse getMenuItemById(Long id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException(id));
        return MenuMapper.toResponse(menuItem);
    }
    public List<MenuItemResponse> getAllMenuItems() {
        List<MenuItem> menuItems = menuItemRepository.findAll();
        return menuItems.stream()
                .map(MenuMapper::toResponse)
                .toList();
    }
}
