package com.example.bookstore.inventory;

import com.example.bookstore.orders.OrderService;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final OrderService orderService;

    public InventoryService(OrderService orderService) {
        this.orderService = orderService;
    }

    public boolean checkOrder(String orderId) {
        return orderService.validate(orderId);
    }
}
