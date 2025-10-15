package com.example.EcomApplication.service;

import com.example.EcomApplication.dto.CartItemRequest;
import com.example.EcomApplication.entity.CartItem;

import java.util.List;

public interface CartItemService {

    boolean addToCart(Long userId, CartItemRequest cartItemRequest);

    boolean deleteCartItem(Long userId, Long productId);

    List<CartItem> getCartItems(Long userId);
}
