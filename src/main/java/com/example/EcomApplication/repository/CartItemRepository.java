package com.example.EcomApplication.repository;

import com.example.EcomApplication.entity.CartItem;
import com.example.EcomApplication.entity.Product;
import com.example.EcomApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
     CartItem findByUserAndProduct(User user, Product product);
     void deleteByUserAndProduct(User user, Product product);
     List<CartItem>findByUser(User user);

     void deleteByUser(User user);
}
