package com.learning;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        CreditCardPayment payment1 = new CreditCardPayment(1000);
        payment1.processPayment();
        payment1.printReceipt();

        UpiCardPayment payment2 = new UpiCardPayment(5623.56);
        payment2.processPayment();
        payment2.printReceipt();
    }
}
