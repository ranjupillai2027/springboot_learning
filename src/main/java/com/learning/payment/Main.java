package com.learning.payment;

import com.learning.model.Customer;
import com.learning.model.Order;
import com.learning.model.OrderItem;
import com.learning.model.Product;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer(101, "Ranju", "ranju@example.com");
        Product laptop = new Product(101,"Laptop", new BigDecimal("52000.00"));
        Product keyboard = new Product(102, "Keyboard", new BigDecimal("2600.00"));

        Order order = new Order(1001, customer);
        order.addItem(new OrderItem(laptop, 1));
        order.addItem(new OrderItem(keyboard, 2));

        System.out.println(order);

        System.out.println("Original total: " + order.calculateTotal());

        // Change the current product price
        laptop.updatePrice(new BigDecimal("55000.00"));

        // Existing order retains its original price
        System.out.println("Updated product price: " + laptop.getPrice());

        System.out.println("Existing order total: "  + order.calculateTotal());

        // Test object equality
        Customer customer2 = new Customer(101, "Another Name", "another@example.com");
        System.out.println("Customers equal: " + customer.equals(customer2));
        System.out.println("Customer hash codes equal: " + (customer.hashCode() == customer2.hashCode()));

        // Payment using constructor injection
        PaymentService paymentService = new PaymentService(new UPIPayment());

        paymentService.payment(order.calculateTotal());
    }
}
