package com.learning.model;

import com.learning.exception.InvalidOrderException;

import java.math.BigDecimal;
import java.util.Objects;

public final class OrderItem {
    private final int productId;
    private final String productName;
    private final BigDecimal unitPrice;
    private final int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null) {
            throw new InvalidOrderException("Product is required");
        }

        if (quantity <= 0) {
            throw new InvalidOrderException("Product Quantity must be positive");
        }

        this.productId = product.getProductId();
        this.productName = product.getProductName();
        this.unitPrice = product.getPrice();
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getAmount() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getSubTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) {
            return true;
        }
        if(!(obj instanceof OrderItem order)) {
            return false;
        }
        return productId == order.productId && quantity == order.quantity
                && unitPrice.equals(order.unitPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, unitPrice, quantity);
    }

    @Override
    public String toString() {
        return "Product {Product Id: " + productId +"\tProduct Name: " + productName
                + "\tUnit Price: " + unitPrice + "\tQuantity: " +quantity;
    }
}
