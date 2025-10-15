package com.example.EcomApplication.controller;

import com.example.EcomApplication.entity.OrderResponse;
import com.example.EcomApplication.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/placeOrder")
    public ResponseEntity<OrderResponse>createOrder(@RequestHeader ("X-User-ID") Long Id){
    return orderService.createOrder(Id)
            .map(orderResponse -> new ResponseEntity<>(orderResponse, HttpStatus.CREATED))
            .orElseGet(() -> ResponseEntity.badRequest().build());

    }


}
