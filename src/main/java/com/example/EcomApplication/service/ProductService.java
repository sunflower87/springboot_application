package com.example.EcomApplication.service;

import com.example.EcomApplication.dto.ProductRequestDto;
import com.example.EcomApplication.dto.ProductResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface ProductService {


    List<ProductResponseDto> searchProducts(String keyword);

    List<ProductResponseDto> getAllProducts();
    ProductResponseDto addProduct(ProductRequestDto productRequestDto);

    Optional<ProductResponseDto> updateProduct(Long id, ProductRequestDto productRequestDto);

    boolean deleteProduct(Long id);
}
