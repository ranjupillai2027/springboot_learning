package com.learning.payment;

import java.math.BigDecimal;

public class PaymentService {

    private final PaymentMethod paymentMethod;

    public PaymentService(PaymentMethod paymentMethod) {
        if (paymentMethod == null) {
            throw new IllegalArgumentException("Payment Method cannot be null");
        }
        this.paymentMethod = paymentMethod;
    }

    public void payment(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment Amount must be positive");
        }
        paymentMethod.processPayment(amount);
    }
}
