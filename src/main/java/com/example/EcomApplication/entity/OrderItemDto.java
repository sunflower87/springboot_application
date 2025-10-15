
package com.example.EcomApplication.entity;
import lombok.Data;
import java.math.BigDecimal;

@Data
    public class OrderItemDto {
        private Long id;
        private Long productId;
        private Integer quantity;
        private BigDecimal price;
        private BigDecimal subTotal;

    public OrderItemDto(Long id, Long id1, BigDecimal price, Integer quantity, BigDecimal multiply) {
    }
}

