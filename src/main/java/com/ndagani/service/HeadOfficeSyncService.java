package com.ndagani.service;

import com.ndagani.dao.ProductDAO;
import com.ndagani.dao.SaleDAO;
import com.ndagani.rmi.HeadOfficeService;
import com.ndagani.rmi.PriceUpdate;
import com.ndagani.rmi.RMIClient;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class HeadOfficeSyncService {

    private final ProductDAO productDAO = new ProductDAO();
    private final SaleDAO saleDAO = new SaleDAO();

    public HeadOfficeSyncResult synchronize(
            String branchCode, LocalDate date) throws Exception {

        // Connect to Head Office
        HeadOfficeService headOffice = RMIClient.connect();

        // Retrieve price updates
        List<PriceUpdate> updates = headOffice.getPriceUpdates();

        // Apply price updates
        for (PriceUpdate update : updates) {

            boolean updated = productDAO.updateProductPrice(
                update.getProductId(),
                update.getNewPrice()
            );

            if (!updated) {
                throw new RuntimeException(
                    "Failed to update product ID: "
                    + update.getProductId()
                );
            }
        }

        // Calculate daily sales
        BigDecimal dailyTotal = saleDAO.getDailySalesTotal(date);

        // Submit daily sales to Head Office
        headOffice.submitDailyTotal(
            branchCode,
            date,
            dailyTotal.doubleValue()
        );

        // Return synchronization information
        return new HeadOfficeSyncResult(
            updates.size(),
            dailyTotal,
            branchCode
        );
    }
}