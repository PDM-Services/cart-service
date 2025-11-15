package com.pdm.cart.controller;

import com.pdm.cart.model.Order;
import com.pdm.cart.model.OrderResponse;
import com.pdm.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart-service")
public class CartController {

    @Autowired
    CartService cartService;

    @PostMapping("/addcart")
    public OrderResponse addToCart(@RequestBody Order order) {
        return cartService.addToCart(order);
    }
}
