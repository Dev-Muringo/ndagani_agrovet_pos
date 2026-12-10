package com.ndagani;

import com.ndagani.model.Sale;
import com.ndagani.model.SaleItem;
import com.ndagani.service.SaleService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class SaleTransactionTest {

    public static void main(String[] args) {

        SaleService saleService = new SaleService();

        // Create the sale
        Sale sale = new Sale(
            0,
            3,
            LocalDateTime.now(),
            "CASH",
            null,
            new BigDecimal("2750.00")
        );

        // Create sale items
        List<SaleItem> items = Arrays.asList(

            new SaleItem(
                0,
                9,
                2,
                new BigDecimal("1700.00")
            ),

            new SaleItem(
                0,
                10,
                3,
                new BigDecimal("1050.00")
            )
        );

        try {

            saleService.processSale(sale, items);

            System.out.println("Sale processed successfully!");

        } catch (Exception e) {

            System.out.println("Sale failed: " + e.getMessage());
        }
    }
}