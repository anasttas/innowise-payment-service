package com.kharlamova.payment_service.service;

import com.kharlamova.payment_service.dto.AskDto;
import com.kharlamova.payment_service.dto.PaymentDto;
import com.kharlamova.payment_service.dto.PaymentResponse;
import com.kharlamova.payment_service.dto.UpdatePaymentDto;
import com.kharlamova.payment_service.entity.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public interface PaymentService {
    PaymentResponse createPayment(PaymentDto paymentDto);

    List<PaymentResponse> getPayments(Long userId, Long orderId, PaymentStatus status);

    BigDecimal getTotalAmountByUserId(Long userId, Instant timeFrom, Instant timeTo);

    BigDecimal getTotalAmount(Instant timeFrom, Instant timeTo);

    AskDto deletePayment(String paymentId);

    PaymentResponse updatePayment(String id, UpdatePaymentDto paymentDto);
}
