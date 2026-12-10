
package com.ndagani;

import com.ndagani.model.Sale;
import com.ndagani.model.SaleItem;
import com.ndagani.service.SaleService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class SaleRollbackTest {

    public static void main(String[] args) {

        SaleService saleService = new SaleService();

        Sale sale = new Sale(
            0,
            3,
            LocalDateTime.now(),
            "CASH",
            null,
            new BigDecimal("36700.00")
        );

        List<SaleItem> items = Arrays.asList(
            new SaleItem(0, 9, 2, new BigDecimal("1700.00")),
            new SaleItem(0, 10, 100, new BigDecimal("35000.00"))
        );

        try {
            saleService.processSale(sale, items);
            System.out.println("Sale processed successfully!");

        } catch (Exception e) {
            System.out.println("Sale failed: " + e.getMessage());
        }
    }
}