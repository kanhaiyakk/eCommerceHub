package com.ecommercehub.dto;

import lombok.Data;
import java.util.Set;

@Data
public class CartDTO {
    private Long id;
    private Set<CartItemDTO> items;
    private Double totalPrice;
}
