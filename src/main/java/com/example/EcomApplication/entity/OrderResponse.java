package com.example.EcomApplication.entity;

import com.example.EcomApplication.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
    private OrderStatus status;
    private List<OrderItemDto> items;

    public OrderResponse(Long id, BigDecimal totalAmount, OrderStatus status, List<OrderItemDto> list, LocalDateTime createdAt) {
    }
}
