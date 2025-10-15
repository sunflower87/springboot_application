package com.example.EcomApplication.impl;

import com.example.EcomApplication.entity.CartItem;
import com.example.EcomApplication.repository.CartItemRepository;
import com.example.EcomApplication.repository.UserRepository;
import com.example.EcomApplication.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    @Override
    public List<CartItem> getCartItems(Long id) {
        return userRepository.findById(id)
                .map(cartItemRepository:: findByUser)
                .orElseGet(List :: of);
    }

    @Override
    public void clearCart(Long id) {
        userRepository.findById(id)
                .ifPresent(user -> cartItemRepository.deleteByUser(user));
    }
}
