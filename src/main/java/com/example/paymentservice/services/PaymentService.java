package com.example.paymentservice.services;

import com.example.paymentservice.paymentgateways.IPaymentGateway;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService{

    private final IPaymentGateway paymentGateway;

    public PaymentService(IPaymentGateway paymentGateway){
        this.paymentGateway = paymentGateway;
    }

    @Override
    public String getPaymentLink(Long amount, String orderId, String phoneNumber, String name, String email) {
        return paymentGateway.getPaymentLink(amount, orderId, phoneNumber, name, email);
    }
}
