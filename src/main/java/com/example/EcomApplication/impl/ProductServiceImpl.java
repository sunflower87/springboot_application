package com.example.EcomApplication.impl;

import com.example.EcomApplication.dto.ProductRequestDto;
import com.example.EcomApplication.dto.ProductResponseDto;
import com.example.EcomApplication.entity.Product;
import com.example.EcomApplication.repository.ProductRepository;
import com.example.EcomApplication.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;


    @Override
    public List<ProductResponseDto> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword).stream().map(this :: mapToProductResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
       return productRepository.findByActiveTrue().stream()
                .map(this :: mapToProductResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
        Product product = new Product();
        updateProductTOProductRequestDto(product, productRequestDto);
          Product savedProduct = productRepository.save(product);
          return mapToProductResponseDto(savedProduct);
    }

    @Override
    public Optional<ProductResponseDto> updateProduct(Long id, ProductRequestDto productRequestDto) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    updateProductTOProductRequestDto(existingProduct, productRequestDto);
                    Product updatedProduct = productRepository.save(existingProduct);
                    return mapToProductResponseDto(updatedProduct);

        });
    }

    @Override
    public boolean deleteProduct(Long id) {
        return productRepository.findById(id)
                .map(product ->{
                    product.setActive(false);
                    productRepository.save(product);
                    return true;
                }).orElse(false);
    }

    private ProductResponseDto mapToProductResponseDto(Product savedProduct) {
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(savedProduct.getId());
        productResponseDto.setName(savedProduct.getName());
        productResponseDto.setDescription(savedProduct.getDescription());
        productResponseDto.setPrice(savedProduct.getPrice());
        productResponseDto.setStockQuantity(savedProduct.getStockQuantity());
        productResponseDto.setCategory(savedProduct.getCategory());
        productResponseDto.setImageUrl(savedProduct.getImageUrl());
        return productResponseDto;
    }

    public void updateProductTOProductRequestDto(Product product, ProductRequestDto productRequestDto){
        product.setName(productRequestDto.getName());
        product.setDescription(productRequestDto.getDescription());
        product.setPrice(productRequestDto.getPrice());
        product.setStockQuantity(productRequestDto.getStockQuantity());
        product.setCategory(productRequestDto.getCategory());
        product.setImageUrl(productRequestDto.getImageUrl());

    }
}
