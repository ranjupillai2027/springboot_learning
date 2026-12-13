package com.learning;

public class PaymentCalculator {

    public void calculatePayment(double amount) {
        System.out.println("Amount is " + amount);
    }

    public void calculatePayment(double amount, double tax) {
        System.out.println("Total Amount is " + (amount + tax));
    }

    public void calculatePayment(double amount, double tax, double discount) {
        System.out.println("Total Amount is " + (amount + tax - discount));
    }
}
