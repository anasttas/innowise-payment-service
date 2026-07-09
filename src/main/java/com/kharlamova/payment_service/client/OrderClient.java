package com.kharlamova.payment_service.client;

import com.kharlamova.payment_service.exception.OrderNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class OrderClient {
    private final RestTemplate restTemplate;

    @Value("${spring.order.service.url}")
    private String orderServiceUrl;

    public void checkOrderExists(Long orderId) {
        try {
            restTemplate.getForObject(
                    orderServiceUrl + "/orders/" + orderId,
                    Object.class
            );

            System.out.println(orderServiceUrl + "/orders/" + orderId);
        } catch (Exception e) {
            System.out.println(orderServiceUrl + "/orders/" + orderId);

            throw new OrderNotFoundException("Order not found: " + orderId);
        }
    }
}
