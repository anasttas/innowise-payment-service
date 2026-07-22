package com.kharlamova.payment_service.service.impl;

import com.kharlamova.payment_service.client.OrderClient;
import com.kharlamova.payment_service.client.RandomNumberClient;
import com.kharlamova.payment_service.dto.AskDto;
import com.kharlamova.payment_service.dto.PaymentDto;
import com.kharlamova.payment_service.dto.PaymentResponse;
import com.kharlamova.payment_service.dto.UpdatePaymentDto;
import com.kharlamova.payment_service.entity.Payment;
import com.kharlamova.payment_service.entity.PaymentStatus;
import com.kharlamova.payment_service.exception.PaymentNotFoundException;
import com.kharlamova.payment_service.kafka.PaymentEventProducer;
import com.kharlamova.payment_service.mapper.PaymentMapper;
import com.kharlamova.payment_service.repository.PaymentRepository;
import com.kharlamova.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;

    private final PaymentMapper paymentMapper;

    private final RandomNumberClient randomNumberClient;

    private final PaymentEventProducer paymentEventProducer;

    private final OrderClient orderClient;

    @Override
    public PaymentResponse createPayment(PaymentDto paymentDto) {
        orderClient.checkOrderExists(paymentDto.getOrderId());

        Payment payment = paymentMapper.makePayment(paymentDto);

        Integer randomNumber = randomNumberClient.getRandomNumber();

        if(randomNumber % 2 == 0)
        {
            payment.setStatus(PaymentStatus.SUCCESS);
        } else {
            payment.setStatus(PaymentStatus.FAILED);
        }
        payment.setTimestamp(Instant.now());

        paymentRepository.save(payment);

        paymentEventProducer.sendCreatePaymentEvent(payment);

        return paymentMapper.makePaymentResponse(payment);
    }

    @Override
    public BigDecimal getTotalAmountByUserId(Long userId, Instant timeFrom, Instant timeTo) {
        BigDecimal totalAmount = paymentRepository
                .getTotalAmountByUserId(userId, timeFrom, timeTo)
                .orElse(BigDecimal.ZERO);

        return totalAmount;
    }

    @Override
    public BigDecimal getTotalAmount(Instant timeFrom, Instant timeTo) {
        BigDecimal totalAmount = paymentRepository
                .getTotalAmount(timeFrom, timeTo)
                .orElse(BigDecimal.ZERO);

        return totalAmount;
    }

    @Override
    public List<PaymentResponse> getPayments(Long userId, Long orderId, PaymentStatus status) {
        List<Payment> payments;

        int filters = 0;

        if (userId != null) filters++;
        if (orderId != null) filters++;
        if (status != null) filters++;

        if (filters > 1) {
            throw new IllegalArgumentException(
                    "Only one filter can be specified: userId, orderId or status"
            );
        }

        if (userId != null) {
            payments = paymentRepository.findAllByUserId(userId);
        } else if (orderId != null) {
            payments = paymentRepository.findAllByOrderId(orderId);
        } else if (status != null) {
            payments = paymentRepository.findAllByStatus(status);
        } else {
            payments = paymentRepository.findAll();
        }

        return payments.stream()
                .map(paymentMapper::makePaymentResponse)
                .toList();
    }

    @Override
    public AskDto deletePayment(String paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found"));

        paymentRepository.deleteById(paymentId);

        return AskDto.makeDefault(true);
    }

    @Override
    public PaymentResponse updatePayment(String id, UpdatePaymentDto paymentDto) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found"));

        payment.setStatus(paymentDto.getStatus());

        paymentRepository.save(payment);

        paymentEventProducer.sendCreatePaymentEvent(payment);

        return paymentMapper.makePaymentResponse(payment);
    }
}
