package com.learning;

public class Customer extends Person
{
    private int customerId;
    private String customerName;
    private String email;

    public Customer(int custId, String custName, String custEmail) {
        super(custName, custEmail);
        if (custId < 0) {
            throw new IllegalArgumentException("Invalid Customer Id");
        }
        this.customerId = custId;
    }

    public void displayCustomerDetails(){
        super.displayPersonDetail();
        System.out.println("Customer Id: " + customerId);
    }
}
