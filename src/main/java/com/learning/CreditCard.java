package com.learning;

import com.learning.payment.PaymentMethod;

public class CreditCard implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of amount " + amount);
    }
}
