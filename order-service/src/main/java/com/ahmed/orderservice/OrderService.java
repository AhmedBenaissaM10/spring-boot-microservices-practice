package com.ahmed.orderservice;


import com.ahmed.orderservice.client.RestaurentClient;
import com.ahmed.orderservice.common.exception.ConflictException;
import com.ahmed.orderservice.common.exception.ResourceNotFoundException;
import com.ahmed.orderservice.dto.CreateOrderRequest;
import com.ahmed.orderservice.dto.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestaurentClient restaurantClient;

    public List<OrderResponse> getOrders() {
        return orderRepository.findAll().stream()
                .map(OrderMapper::toResponse)
                .toList();
    }

    public OrderResponse getOrderById(Long id) {
        return OrderMapper.toResponse(findOrThrow(id));
    }

    public OrderResponse createOrder(CreateOrderRequest request) {
        var menuItem = restaurantClient.getMenuItem(request.menuItemId());

        if (!menuItem.available()) {
            throw new ConflictException("Menu item with id " + request.menuItemId() + " is not available");
        }

        var order = new Order(menuItem.id(), request.quantity(), menuItem.price());
        return OrderMapper.toResponse(orderRepository.save(order));
    }

    private Order findOrThrow(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
    }
}
