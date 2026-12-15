package com.learning.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Order {

    private final int orderId;
    private final Customer customer;
    private final List<OrderItem> orderItems = new ArrayList<>();

    public Order(int orderId, Customer customer) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Order Id cannot be 0 or negative value");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer is required");
        }
        this.orderId = orderId;
        this.customer = customer;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getOrderItems() {
        return List.copyOf(orderItems);
    }

    public void addItem(OrderItem orderItem) {
        if (orderItem == null) {
            throw new IllegalArgumentException("Order Item cannot be null");
        }
        orderItems.add(orderItem);
    }

    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem items : orderItems) {
            total = total.add(items.getSubTotal());
        }
        return total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Order order)) {
            return false;
        }
        return orderId == order.orderId;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(orderId);
    }

    @Override
    public String toString() {
        return "Order {Order Id: " + orderId +"\tCustomer Id: " + customer.getCustomerId()
                + "\tItem Count: " + orderItems.size() + "\tTotal: " + calculateTotal();
    }
}
