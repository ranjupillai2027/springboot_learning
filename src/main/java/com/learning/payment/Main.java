package com.learning.payment;

public class Main {
    public static void main(String[] args) {

        PaymentService paymentService = new PaymentService();

        PaymentMethod payment1 = new CreditCardPayment();
        PaymentMethod payment2 = new UPIPayment();

        paymentService.payment(payment1, 5000);
        paymentService.payment(payment2, 1000);
    }
}
