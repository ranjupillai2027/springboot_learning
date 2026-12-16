package com.learning.payment;

import com.learning.exception.InvalidOrderException;
import com.learning.exception.InvalidOrderStateException;
import com.learning.model.Customer;
import com.learning.model.Order;

public class MainOrder {
    public static void main() {
        try {
            Customer customer = new Customer(1, "Ranju", "ranju.pillai@gmail.com");
            Order order = new Order(101, customer);
            System.out.println("Order created successfully");
            System.out.println("Status: " + order.getOrderStatus());

            order.confirm();
            order.markAsPaid();
            order.ship();
            order.deliver();
            System.out.println("Final Status: " + order.getOrderStatus());

        } catch (InvalidOrderException e) {
            System.out.println("Order validation failed: " + e.getMessage());

        } catch (InvalidOrderStateException e) {
            System.out.println("Order operation failed: " + e.getMessage());

        } catch (Exception e) {
            // Unexpected failure: log the full exception in a real application.
            System.out.println("Unexpected error occurred.");
            e.printStackTrace();
        }
    }
}
