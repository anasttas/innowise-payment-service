package com.kharlamova.payment_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentDto {
    private String id;

    @NotNull(message = "Order id should not be null")
    private Long orderId;

    @NotNull(message = "User id should not be null")
    private Long userId;

    @Field(targetType = FieldType.DECIMAL128)
    @NotNull(message = "Payment amount id should not be null")
    private BigDecimal paymentAmount;
}
