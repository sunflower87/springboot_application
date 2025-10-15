package com.example.EcomApplication.impl;

import com.example.EcomApplication.dto.CartItemRequest;
import com.example.EcomApplication.entity.CartItem;
import com.example.EcomApplication.entity.Product;
import com.example.EcomApplication.entity.User;
import com.example.EcomApplication.repository.CartItemRepository;
import com.example.EcomApplication.repository.ProductRepository;
import com.example.EcomApplication.repository.UserRepository;
import com.example.EcomApplication.service.CartItemService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartItemServiceImpl implements CartItemService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;

    public boolean addToCart(Long userId, CartItemRequest cartItemRequest) {

        //Look for the product
        Optional<Product> productOpt = productRepository.findById(cartItemRequest.getProductId());
        if (productOpt.isEmpty()) {
            return false;
        }

        Product product = productOpt.get();
        if (product.getStockQuantity() < cartItemRequest.getQuantity()) {
            return false;
        }

        //look for userid
        Optional<User> userIdOpt = userRepository.findById(Long.valueOf(userId));
        if (userIdOpt.isEmpty()) {
            return false;
        }

        User user = userIdOpt.get();
        CartItem existingCartItem = cartItemRepository.findByUserAndProduct(user, product);
        if (existingCartItem != null) {
            //update the quantity and price
            existingCartItem.setStockQuantity(cartItemRequest.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getStockQuantity())));
            cartItemRepository.save(existingCartItem);
            System.out.println("Updated existing cart item: " + existingCartItem);
        } else {
            //create a new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItemRequest.getQuantity())));
            cartItem.setStockQuantity(cartItemRequest.getQuantity());
            cartItemRepository.save(cartItem);
            System.out.println("Updated existing cart item: " + cartItem);
        }
        return true;
    }


    public boolean deleteCartItem(Long userId, Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        //look for userid
        Optional<User> userIdOpt = userRepository.findById(userId);

        if (productOpt.isPresent() && userIdOpt.isPresent()) {
            cartItemRepository.deleteByUserAndProduct(userIdOpt.get(), productOpt.get());
            return true;
        }
        return false;
    }

    @Override
    public List<CartItem> getCartItems(Long userId) {
        return userRepository.findById(userId)
                .map(cartItemRepository :: findByUser)
                .orElseGet(List :: of);

    }

}



