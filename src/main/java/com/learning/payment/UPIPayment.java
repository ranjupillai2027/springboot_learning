package com.learning.payment;

import java.math.BigDecimal;

public class UPIPayment implements PaymentMethod{
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("Processing UPI payment of amount " + amount);
    }
}
