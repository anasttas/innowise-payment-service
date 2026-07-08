package com.kharlamova.payment_service.mapper;

import com.kharlamova.payment_service.dto.PaymentDto;
import com.kharlamova.payment_service.dto.PaymentResponse;
import com.kharlamova.payment_service.entity.Payment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMapper {
    Payment makePayment(PaymentDto paymentDto);

    PaymentDto makePaymentDto(Payment payment);

    PaymentResponse makePaymentResponse(Payment payment);
}
