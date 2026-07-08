package com.kharlamova.payment_service.controller;

import com.kharlamova.payment_service.dto.PaymentDto;
import com.kharlamova.payment_service.dto.PaymentResponse;
import com.kharlamova.payment_service.entity.PaymentStatus;
import com.kharlamova.payment_service.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/shop/payments")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentDto paymentDto) {
        return new ResponseEntity<>(
                paymentService.createPayment(paymentDto),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<PaymentResponse>> getPayments(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) PaymentStatus status) {

        return new ResponseEntity<>(
                paymentService.getPayments(userId, orderId, status),
                HttpStatus.ACCEPTED
        );
    }

    @GetMapping("/total")
    public BigDecimal getTotalAmountByUser(
            @RequestParam Instant from,
            @RequestParam Instant to,
            @RequestParam Long userId) {

        return paymentService.getTotalAmountByUserId(userId, from, to);
    }

    @GetMapping("/total/all")
    public BigDecimal getTotalAmount(
            @RequestParam Instant from,
            @RequestParam Instant to) {
        return paymentService.getTotalAmount(from, to);
    }
}
