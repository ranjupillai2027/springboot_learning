package com.learning.model;

import com.learning.exception.InvalidOrderException;
import com.learning.exception.InvalidOrderStateException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.learning.model.OrderStatus.CREATED;

public final class Order {

    private final int orderId;
    private final Customer customer;
    private final List<OrderItem> orderItems = new ArrayList<>();
    private OrderStatus orderStatus;

    public Order(int orderId, Customer customer) {
        if (orderId <= 0) {
            throw new InvalidOrderException("Order Id cannot be 0 or negative value");
        }
        if (customer == null) {
            throw new InvalidOrderException("Customer is required");
        }
        this.orderId = orderId;
        this.customer = customer;
        this.orderStatus = CREATED;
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

    public OrderStatus getOrderStatus() {
        return orderStatus;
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

    public void confirm() {
        changeStatus(OrderStatus.CONFIRMED);
    }

    public void markAsPaid() {
        changeStatus(OrderStatus.PAID);
    }

    public void ship() {
        changeStatus(OrderStatus.SHIPPED);
    }

    public void deliver() {
        changeStatus(OrderStatus.DELIVERED);
    }

    public void cancel() {
        changeStatus(OrderStatus.CANCELLED);
    }

    private void changeStatus(OrderStatus newStatus) {
        boolean isValidTransition = switch (this.orderStatus) {
            case CREATED -> newStatus == OrderStatus.CONFIRMED || newStatus == OrderStatus.CANCELLED;

            case CONFIRMED -> newStatus == OrderStatus.PAID || newStatus == OrderStatus.CANCELLED;

            case PAID -> newStatus == OrderStatus.SHIPPED || newStatus == OrderStatus.CANCELLED;

            case SHIPPED -> newStatus == OrderStatus.DELIVERED;

            case DELIVERED, CANCELLED -> false;
        };
        if (!isValidTransition) {
            throw new InvalidOrderStateException("Cannot change order status from "
                    + this.orderStatus + " to " + newStatus
            );
        }
        this.orderStatus = newStatus;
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
