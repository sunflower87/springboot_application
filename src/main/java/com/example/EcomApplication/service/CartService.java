package com.example.EcomApplication.service;

import com.example.EcomApplication.entity.CartItem;

import java.util.List;

public interface CartService {

    List<CartItem> getCartItems(Long id);

    void clearCart(Long id);
}
