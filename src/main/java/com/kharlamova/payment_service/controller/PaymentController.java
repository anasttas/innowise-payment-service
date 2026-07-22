package com.kharlamova.payment_service.controller;

import com.kharlamova.payment_service.dto.AskDto;
import com.kharlamova.payment_service.dto.PaymentDto;
import com.kharlamova.payment_service.dto.PaymentResponse;
import com.kharlamova.payment_service.dto.UpdatePaymentDto;
import com.kharlamova.payment_service.entity.PaymentStatus;
import com.kharlamova.payment_service.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/shop/payments")
public class PaymentController {
    private final PaymentService paymentService;

    @PreAuthorize("hasRole('ADMIN') or #paymentDto.userId == authentication.principal.userId")
    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentDto paymentDto) {
        return new ResponseEntity<>(
                paymentService.createPayment(paymentDto),
                HttpStatus.CREATED
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<PaymentResponse>> getPayments(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) PaymentStatus status) {
        return new ResponseEntity<>(
                paymentService.getPayments(userId, orderId, status),
                HttpStatus.OK
        );
    }

    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.userId")
    @GetMapping("/total")
    public BigDecimal getTotalAmountByUser(
            @RequestParam Instant from,
            @RequestParam Instant to,
            @RequestParam Long userId) {
        return paymentService.getTotalAmountByUserId(userId, from, to);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/total/all")
    public BigDecimal getTotalAmount(
            @RequestParam Instant from,
            @RequestParam Instant to) {
        return paymentService.getTotalAmount(from, to);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{payment_id}")
    public ResponseEntity<AskDto> deletePayment(@PathVariable("payment_id") String paymentId) {
        AskDto deletedUserDto = paymentService.deletePayment(paymentId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(deletedUserDto);
    }

    @PreAuthorize("hasRole('ADMIN') or #paymentDto.userId == authentication.principal.userId")
    @PatchMapping("/{payment_id}")
    public ResponseEntity<PaymentResponse> updatePayment(@PathVariable("payment_id") String paymentId,
                                              @RequestBody @Valid UpdatePaymentDto paymentDto
    ) {
        PaymentResponse updatedPayment = paymentService.updatePayment(paymentId, paymentDto);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updatedPayment);
    }
}
