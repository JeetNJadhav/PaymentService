package com.example.paymentservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GeneratePaymentLinkRequestDto {
    Long amount;
    String orderId;
    String phoneNumber;
    String name;
    String email;
}
