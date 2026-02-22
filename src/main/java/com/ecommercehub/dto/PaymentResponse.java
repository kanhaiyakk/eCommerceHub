package com.ecommercehub.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PaymentResponse {
    private Long id;
    private Long orderId;
    private String transactionId;
    private Double amount;
    private String status;
    private LocalDateTime paymentDate;
}
