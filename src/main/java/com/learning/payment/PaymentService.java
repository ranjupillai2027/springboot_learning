package com.learning.payment;

public class PaymentService {
    public void payment(PaymentMethod paymentMethod, double amount){
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be less than 0");
        }
        paymentMethod.processPayment(amount);
    }
}
