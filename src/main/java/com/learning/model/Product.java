package com.learning.model;

import java.math.BigDecimal;
import java.util.Objects;

public final class Product {
    private final int productId;
    private final String productName;
    private BigDecimal price;

    public Product(int productId, String productName, BigDecimal price) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product Id must be positive");
        }

        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be null");
        }
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public void validatePrice(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
    }

    public void updatePrice(BigDecimal price) {
        validatePrice(price);
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) {
            return true;
        }
        if(!(obj instanceof Product prod)) {
            return false;
        }
        return productId == prod.productId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }

    @Override
    public String toString() {
        return "Product {Product Id: " + productId +"\tProduct Name: " + productName
                + "\tAmount: " + price;
    }
}
