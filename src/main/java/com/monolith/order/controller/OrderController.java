package com.monolith.order.controller;

import com.monolith.order.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/order")
public class OrderController {

    private List<Order> orders = new ArrayList<>();

    @PostMapping(value = "/createOrder")
    public Order createOrder(@RequestBody Order order) {
        orders.add(order);
        return order;
    }

    @GetMapping(value = "/getOrders")
    public List<Order> getOrders() {
        return orders;
    }
}
