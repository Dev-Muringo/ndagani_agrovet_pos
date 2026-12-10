package com.ndagani.service;

import java.math.BigDecimal;

public class HeadOfficeSyncResult {

    private final int updatesReceived;
    private final BigDecimal dailyTotal;
    private final String branchCode;

    public HeadOfficeSyncResult(
            int updatesReceived,
            BigDecimal dailyTotal,
            String branchCode) {

        this.updatesReceived = updatesReceived;
        this.dailyTotal = dailyTotal;
        this.branchCode = branchCode;
    }

    public int getUpdatesReceived() {
        return updatesReceived;
    }

    public BigDecimal getDailyTotal() {
        return dailyTotal;
    }

    public String getBranchCode() {
        return branchCode;
    }
}