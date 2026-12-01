package com.demo.order.controller;

import com.demo.order.model.ApiResponse;
import com.demo.order.model.OrderDto;
import com.demo.order.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// OWN endpoints of this service (the API contract that other services depend on)
// BREAKING CHANGE (Level 8): URL versioned /api/orders → /api/v3/orders + ApiResponse wrapper
@RestController
@RequestMapping("/api/v3/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<OrderDto>> getAll() {
        List<OrderDto> orders = service.getAll();
        return new ApiResponse<>(orders, "success", "Orders fetched", System.currentTimeMillis(), orders.size());
    }

    @GetMapping("/{id}")
    public ApiResponse<OrderDto> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(o -> new ApiResponse<>(o, "success", "Order found", System.currentTimeMillis(), 1))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }
}
