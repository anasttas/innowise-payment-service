package com.kharlamova.payment_service.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kharlamova.payment_service.entity.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutionException;

@Component
@RequiredArgsConstructor
public class PaymentEventProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper;

    @Value("${kafka.topics.create-payment}")
    private String createPaymentTopic;

    public void sendCreatePaymentEvent(Payment payment) {
        CreatePaymentEvent event = new CreatePaymentEvent(
                "CREATE_PAYMENT",
                payment.getId(),
                payment.getOrderId(),
                payment.getUserId(),
                payment.getStatus(),
                payment.getPaymentAmount(),
                payment.getTimestamp()
        );

        try {
            String message = objectMapper.writeValueAsString(event);

            kafkaTemplate.send(
                    createPaymentTopic,
                    payment.getOrderId().toString(),
                    message
            ).get();

        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Failed to serialize CREATE_PAYMENT event",
                    e
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Kafka send interrupted",
                    e
            );
        } catch (ExecutionException e) {
            throw new IllegalStateException(
                    "Failed to publish CREATE_PAYMENT event",
                    e
            );
        }
    }
}
