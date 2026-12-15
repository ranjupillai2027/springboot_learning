package com.learning.model;

import java.util.Objects;

public final class Customer {
    private final int customerId;
    private final String customerName;
    private final String email;

    public Customer(int customerId, String customerName, String email) {

        if (customerId <= 0) {
            throw new IllegalArgumentException("Customer Id must be positive");
        }

        if (customerName == null) {
            throw new IllegalArgumentException("Customer name cannot be null");
        }

        if (email == null) {
            throw new IllegalArgumentException("Customer Email cannot be null");
        }

        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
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

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(!(obj instanceof Customer other)) {
            return false;
        }
        return customerId == other.customerId;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(customerId);
    }

    @Override
    public String toString() {
        return "Customer {Customer Id: " + customerId +"\tCustomer Name: " + customerName
                + "\tEmail: " + email;
    }
}
