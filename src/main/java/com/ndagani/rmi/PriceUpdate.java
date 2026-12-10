package com.ndagani.rmi;

import java.io.Serializable;
import java.math.BigDecimal;

public final class PriceUpdate implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int productId;
    private final BigDecimal newPrice;

    public PriceUpdate(int productId, BigDecimal newPrice) {
        this.productId = productId;
        this.newPrice = newPrice;
    }

    public int getProductId() {
        return productId;
    }

    public BigDecimal getNewPrice() {
        return newPrice;
    }
}