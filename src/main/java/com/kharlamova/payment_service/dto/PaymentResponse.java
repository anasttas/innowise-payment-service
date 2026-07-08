package com.kharlamova.payment_service.dto;

import com.kharlamova.payment_service.entity.PaymentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {
    private String id;

    private Long orderId;

    private Long userId;

    private PaymentStatus status;

    private Instant timesTamp;

    private BigDecimal paymentAmount;
}
