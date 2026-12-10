
package com.ndagani.model;

import java.math.BigDecimal;

public class DailySalesReport {

    private String productName;
    private int quantitySold;
    private BigDecimal amountEarned;

    public DailySalesReport(
            String productName,
            int quantitySold,
            BigDecimal amountEarned) {

        this.productName = productName;
        this.quantitySold = quantitySold;
        this.amountEarned = amountEarned;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public BigDecimal getAmountEarned() {
        return amountEarned;
    }
}