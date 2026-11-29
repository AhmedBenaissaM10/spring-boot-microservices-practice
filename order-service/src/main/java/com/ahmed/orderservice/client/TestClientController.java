package com.ahmed.orderservice.client;

import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TestClientController {
    private final RestaurentClient restaurentClient;

    @GetMapping("/test/menu-items/{id}")
    public MenuItemResponse getMenuItemById(@PathVariable Long id) {
        return restaurentClient.getMenuItem(id);
    }
}
