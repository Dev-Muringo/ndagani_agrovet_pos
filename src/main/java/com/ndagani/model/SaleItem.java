package com.ndagani.model;

import java.math.BigDecimal;

public class SaleItem {

    private int saleId;
    private int productId;
    private int quantity;
    private BigDecimal lineTotal;

    // Constructor
    public SaleItem(int saleId, int productId, int quantity, BigDecimal lineTotal) {
        this.saleId = saleId;
        this.productId = productId;
        this.quantity = quantity;
        this.lineTotal = lineTotal;
    }

    // Getters
    public int getSaleId() {
        return saleId;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    // Setters
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setLineTotal(BigDecimal lineTotal) {
        this.lineTotal = lineTotal;
    }
}