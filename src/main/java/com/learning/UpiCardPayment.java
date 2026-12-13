package com.learning;

public class UpiCardPayment extends Payment{

    public UpiCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI Card Payment");
    }
}
