package com.example.EcomApplication.impl;

import com.example.EcomApplication.OrderStatus;
import com.example.EcomApplication.entity.*;
import com.example.EcomApplication.repository.OrderRepository;
import com.example.EcomApplication.repository.UserRepository;
import com.example.EcomApplication.service.CartService;
import com.example.EcomApplication.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public Optional<OrderResponse> createOrder(Long id) {

        //validate cart item
        List<CartItem> cartItemList = cartService.getCartItems(id);
        if (cartItemList.isEmpty()) {
            return Optional.empty();
        }

        //validate user
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            return Optional.empty();
        }
        User user = userOptional.get();

        BigDecimal totalPrice = cartItemList.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        //create order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

        List<OrderItem> orderItems = cartItemList.stream()
                .map(item -> new OrderItem(
                        null,
                        item.getProduct(),
                        item.getStockQuantity(),
                        item.getPrice(),
                        order
                )).collect(Collectors.toList());
        order.setOrderItems(orderItems);
        Order saveOrder = orderRepository.save(order);

        //clear cart
       // cartService.clearCart(id);

        return Optional.of(mapToOrderResponse(saveOrder));
    }

    private OrderResponse mapToOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getOrderItems().stream()
                        .map(orderItem -> new OrderItemDto(
                                orderItem.getId(),
                                orderItem.getProduct().getId(),
                                orderItem.getPrice(),
                                orderItem.getQuantity(),
                                orderItem.getPrice().multiply(new BigDecimal(orderItem.getQuantity()))
                        )).toList(),
                order.getCreatedAt()
        );
    }
}