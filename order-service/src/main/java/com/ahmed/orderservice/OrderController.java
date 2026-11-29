package com.ahmed.orderservice;


import com.ahmed.orderservice.common.dto.ApiResponse;
import com.ahmed.orderservice.dto.CreateOrderRequest;
import com.ahmed.orderservice.dto.OrderResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public ApiResponse<List<OrderResponse>> getOrders() {
        return ApiResponse.ok(this.orderService.getOrders());
    }
    @GetMapping("/{id}")
    public ApiResponse<OrderResponse> getOrderById(@PathVariable Long id) {
        return ApiResponse.ok(this.orderService.getOrderById(id));
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request){
        return ApiResponse.created(this.orderService.createOrder(request));
    }

}
