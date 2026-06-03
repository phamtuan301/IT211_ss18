package com.example.ex1ss18.controller;
import com.example.ex1ss18.dto.OrderRequest;
import com.example.ex1ss18.dto.UpdateStatusRequest;
import com.example.ex1ss18.entity.Order;
import com.example.ex1ss18.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(
            OrderService orderService
    ) {
        this.orderService = orderService;
    }

    // CUSTOMER CREATE ORDER
    @PostMapping
    public Order createOrder(
            @RequestBody OrderRequest request,
            Authentication authentication
    ) {
        return orderService.createOrder(
                request,
                authentication
        );
    }

    // CUSTOMER VIEW OWN ORDERS
    @GetMapping("/my")
    public List<Order> getMyOrders(
            Authentication authentication
    ) {
        return orderService.getMyOrders(authentication);
    }

    // STAFF/ADMIN VIEW ALL
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // STAFF UPDATE STATUS
    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest request
    ) {
        return orderService.updateStatus(
                id,
                request.getStatus()
        );
    }
}


