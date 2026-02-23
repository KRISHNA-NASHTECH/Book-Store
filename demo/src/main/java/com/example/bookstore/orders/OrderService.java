package com.example.bookstore.orders;

import com.example.bookstore.orders.internal.OrderValidator;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderValidator validator;

    public OrderService(OrderValidator validator) {
        this.validator = validator;
    }

    public boolean validate(String orderId) {
        return validator.isValid(orderId);
    }
}