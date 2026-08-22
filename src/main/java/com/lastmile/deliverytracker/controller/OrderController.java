package com.lastmile.deliverytracker.controller;

import com.lastmile.deliverytracker.dto.CreateOrderRequest;
import com.lastmile.deliverytracker.dto.OrderResponse;
import com.lastmile.deliverytracker.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(
            @Valid @RequestBody CreateOrderRequest request,
            Authentication authentication
    ) {

        return orderService.createOrder(
                request,
                authentication.getName()
        );
    }
}