package com.example.paymentservice.controllers;

import com.example.paymentservice.dtos.GeneratePaymentLinkRequestDto;
import com.example.paymentservice.services.IPaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    private final IPaymentService paymentService;

    public PaymentController(IPaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping("/payment")
    public String generatePaymentLink(@RequestBody GeneratePaymentLinkRequestDto generatePaymentLinkRequestDto) {
        return paymentService.getPaymentLink(generatePaymentLinkRequestDto.getAmount(),
                generatePaymentLinkRequestDto.getOrderId(),
                generatePaymentLinkRequestDto.getPhoneNumber(),
                generatePaymentLinkRequestDto.getName(),
                generatePaymentLinkRequestDto.getEmail());

    }
}
