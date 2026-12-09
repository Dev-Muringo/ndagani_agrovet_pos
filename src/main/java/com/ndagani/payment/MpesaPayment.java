package com.ndagani.payment;

import java.time.LocalDateTime;
import java.util.UUID;

public class MpesaPayment extends Payment {

    private String transactionCode;

    public MpesaPayment(String transactionCode) {

        if (transactionCode == null ||
            transactionCode.trim().length() != 10) {

            throw new IllegalArgumentException(
                "M-Pesa transaction code must contain exactly 10 characters."
            );
        }

        this.transactionCode = transactionCode.trim();
    }

    @Override
    public Receipt process(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero."
            );
        }

        return new Receipt(
            UUID.randomUUID().toString(),
            amount,
            0,
            "M-Pesa",
            LocalDateTime.now()
        );
    }
}