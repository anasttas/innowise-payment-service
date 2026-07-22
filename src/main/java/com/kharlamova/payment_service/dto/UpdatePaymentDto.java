package com.kharlamova.payment_service.dto;

import com.kharlamova.payment_service.entity.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdatePaymentDto {
    private String id;

    private Long userId;

    private PaymentStatus status;
}
