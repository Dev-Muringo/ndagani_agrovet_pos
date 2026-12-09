package com.ndagani.model;

import java.math.BigDecimal;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CartItem {

    private Product product;

    private final IntegerProperty quantity =
            new SimpleIntegerProperty();

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity.set(quantity);
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity.get();
    }

    public void setQuantity(int quantity) {
        this.quantity.set(quantity);
    }

    public IntegerProperty quantityProperty() {
        return quantity;
    }

    public BigDecimal getSubtotal() {
        return product.getUnitPrice()
                .multiply(BigDecimal.valueOf(getQuantity()));
    }
}