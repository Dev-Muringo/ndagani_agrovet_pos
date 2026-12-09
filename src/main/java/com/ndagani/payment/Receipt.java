package com.ndagani.payment;

import java.time.LocalDateTime;

public final class Receipt {

    private final String receiptNumber;
    private final double amountPaid;
    private final double change;
    private final String paymentMethod;
    private final LocalDateTime paymentTime;

    public Receipt(String receiptNumber, double amountPaid,
                   double change, String paymentMethod,
                   LocalDateTime paymentTime) {

        this.receiptNumber = receiptNumber;
        this.amountPaid = amountPaid;
        this.change = change;
        this.paymentMethod = paymentMethod;
        this.paymentTime = paymentTime;
    }

    public String getReceiptNumber() {
        return receiptNumber;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getChange() {
        return change;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }
}