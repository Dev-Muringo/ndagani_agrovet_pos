
package com.ndagani.service;

import com.ndagani.config.DBConnection;

import com.ndagani.model.Sale;
import com.ndagani.model.SaleItem;

import com.ndagani.dao.SaleDAO;
import com.ndagani.dao.SaleItemDAO;
import com.ndagani.dao.ProductDAO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class SaleService {

    // DAO objects
    private final SaleDAO saleDAO = new SaleDAO();
    private final SaleItemDAO saleItemDAO = new SaleItemDAO();
    private final ProductDAO productDAO = new ProductDAO();

    // PROCESS SALE
    public void processSale(Sale sale, List<SaleItem> items)
            throws SQLException {

        try (Connection conn = DBConnection.getConnection()) {

            // Start transaction
            conn.setAutoCommit(false);

            try {

                // 1. Insert main sale and retrieve generated sale ID
                int saleId = saleDAO.insertSale(conn, sale);

                // 2. Process every product in the sale
                for (SaleItem item : items) {

                    SaleItem saleItem = new SaleItem(
                        saleId,
                        item.getProductId(),
                        item.getQuantity(),
                        item.getLineTotal()
                    );

                    // Insert sale item
                    saleItemDAO.insertSaleItem(conn, saleItem);

                    // Reduce product stock
                    productDAO.reduceStock(
                        conn,
                        item.getProductId(),
                        item.getQuantity()
                    );
                }

                // 3. Commit transaction
                conn.commit();

            } catch (SQLException e) {

                // 4. Roll back if any database operation fails
                conn.rollback();

                throw e;
            }
        }
            }
}
