package com.kharlamova.payment_service.kafka;

import com.kharlamova.payment_service.entity.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePaymentEvent {
    private String eventType;

    private String paymentId;

    private Long orderId;

    private Long userId;

    private PaymentStatus paymentStatus;

    private BigDecimal paymentAmount;

    private Instant timestamp;
}
