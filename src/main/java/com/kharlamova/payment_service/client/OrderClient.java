package com.kharlamova.payment_service.client;

import com.kharlamova.payment_service.exception.OrderNotFoundException;
import com.kharlamova.payment_service.exception.OrderServiceUnavailableException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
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
        } catch (RestClientResponseException ex) {
            if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new OrderNotFoundException("Order not found: " + orderId);
            }

            throw ex;

        } catch (ResourceAccessException ex) {
            throw new OrderServiceUnavailableException("Order service is unavailable");
        }
    }
}
