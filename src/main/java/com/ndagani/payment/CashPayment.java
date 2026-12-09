
package com.ndagani.payment;

import java.time.LocalDateTime;
import java.util.UUID;

public class CashPayment extends Payment {

    private double cashReceived;

    public CashPayment(double cashReceived) {
        this.cashReceived = cashReceived;
    }

    @Override
    public Receipt process(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        if (cashReceived < amount) {
            throw new IllegalArgumentException("Insufficient cash received.");
        }

        double change = cashReceived - amount;

        return new Receipt(
            UUID.randomUUID().toString(),
            cashReceived,
            change,
            "Cash",
            LocalDateTime.now()
        );
    }
}