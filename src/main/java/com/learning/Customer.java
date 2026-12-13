package com.learning;

public class Customer
{
    private int customerId;
    private String customerName;
    private String email;

    public Customer(int custId, String custName, String custEmail) {
        if (custName == null) {
            throw new IllegalArgumentException("Customer name is required");
        }
        if (custEmail == null) {
            throw new IllegalArgumentException("Email is required");
        }
        this.customerId = custId;
        this.customerName = custName;
        this.email = custEmail;
    }

    public int getCustomerId() {
        return customerId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public String getEmail() {
        return email;
    }

    public void displayCustomerDetails(){
        System.out.println("Customer Id: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Email: " + email);
    }
}
