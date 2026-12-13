package com.learning;

public abstract class Payment {

    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    //Abstract method
    public abstract void processPayment();

    //Concrete Method
    public void printReceipt(){
        System.out.println("Payment Amount: " + amount);
    }
}
