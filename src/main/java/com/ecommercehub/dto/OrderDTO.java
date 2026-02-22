package com.ecommercehub.dto;

import com.ecommercehub.entity.OrderStatus;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDTO {
    private Long id;
    private List<OrderItemDTO> items;
    private Double totalAmount;
    private OrderStatus status;
    private LocalDateTime orderDate;
    private AddressDTO shippingAddress;
    private String transactionId;
}
