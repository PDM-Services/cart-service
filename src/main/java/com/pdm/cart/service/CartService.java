package com.pdm.cart.service;


import com.pdm.cart.model.Order;
import com.pdm.cart.model.OrderResponse;
import org.springframework.web.bind.annotation.RequestBody;

public interface CartService {
    public OrderResponse addToCart(Order order);
}
