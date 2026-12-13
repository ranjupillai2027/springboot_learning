package com.learning;

public class WalletPayment implements IRefunable, IPaymentMethod{
    @Override
    public void processPayment(double amount) {
        System.out.println("Processed payment of amount " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund received of amount " + amount);
    }
}
