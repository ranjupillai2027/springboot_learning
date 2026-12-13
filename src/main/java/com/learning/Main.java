package com.learning;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Customer customer1 = new Customer(101, "Ranju", "ranju.pillai@gmail.com");
        Customer customer2 = new Customer(102, "Sumit", "sumit.pillai@gmail.com");
        Product product1 = new Product(101, "Laptop", new BigDecimal("5200"));
        Product product2 = new Product(102, "Keyboard", new BigDecimal("2600"));
        Product product3 = new Product(103, "Mouse", new BigDecimal("2000"));
        customer1.displayCustomerDetails();
        customer2.displayCustomerDetails();
        product1.displayProductDetail();
        product2.displayProductDetail();
        product3.displayProductDetail();
        // Update one product's price.
        product3.priceUpdate(new BigDecimal("9600"));
        //Try setting a negative price and observe what happens.
        Product product4 = new Product(103, "Mouse", new BigDecimal("-56"));
    }
}
