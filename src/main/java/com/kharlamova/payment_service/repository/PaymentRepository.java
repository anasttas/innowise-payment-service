package com.kharlamova.payment_service.repository;

import com.kharlamova.payment_service.entity.Payment;
import com.kharlamova.payment_service.entity.PaymentStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends MongoRepository<Payment, String> {
    List<Payment> findAllByUserId(Long userId, Pageable pageable);

    List<Payment> findAllByOrderId(Long orderId, Pageable pageable);

    List<Payment> findAllByStatus(PaymentStatus status, Pageable pageable);

    @Aggregation(pipeline = {
            "{ $match: { userId: ?0, timestamp: { $gte: ?1, $lte: ?2 } } }",
            "{ $group: { _id: null, total: { $sum: '$paymentAmount' } } }"
    })
    Optional<BigDecimal> getTotalAmountByUserId(Long userId, Instant from, Instant to);

    @Aggregation(pipeline = {
            "{ $match: { timestamp: { $gte: ?0, $lte: ?1 } } }",
            "{ $group: { _id: null, total: { $sum: '$paymentAmount' } } }"
    })
    Optional<BigDecimal> getTotalAmount(Instant from, Instant to);
}
