package com.pdm.cart.service;

import com.pdm.cart.model.Order;
import com.pdm.cart.model.OrderResponse;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {

    @Override
    public OrderResponse addToCart(Order order) {
        return new OrderResponse(order.getOrderId(), "Added to Cart Successfully");
    }
}
