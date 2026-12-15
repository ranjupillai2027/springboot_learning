package com.learning;

import com.learning.payment.PaymentMethod;

import java.math.BigDecimal;

public class CreditCard implements PaymentMethod {
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("Processing credit card payment of amount " + amount);
    }
}
