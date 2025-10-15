package com.example.EcomApplication.controller;

import com.example.EcomApplication.dto.CartItemRequest;
import com.example.EcomApplication.entity.CartItem;
import com.example.EcomApplication.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {
    private final CartItemService cartItemService;

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") Long userId,
                                            @RequestBody CartItemRequest cartItemRequest) {
        if (!cartItemService.addToCart(userId, cartItemRequest)) {
            return ResponseEntity.badRequest().body("Porduct out of stock or user not found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<Void> removeCartItem(@RequestHeader("X-User-ID") Long userId, @PathVariable Long productId) {
        boolean deleted = cartItemService.deleteCartItem(userId, productId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/cartItems")
    public ResponseEntity<List<CartItem>> getCartItems(@RequestHeader("X-User-ID") Long userId) {

        return ResponseEntity.ok(cartItemService.getCartItems(userId));
    }
}



