package com.ndagani.dao;

import com.ndagani.config.DBConnection;
import com.ndagani.model.SaleItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class SaleItemDAO {
// GET ITEMS BY SALE ID
public List<SaleItem> getItemsBySaleId(int saleId) {

    List<SaleItem> items = new ArrayList<>();

    String sql = "SELECT * FROM sale_items WHERE sale_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, saleId);

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                SaleItem item = new SaleItem(
                    rs.getInt("sale_id"),
                    rs.getInt("product_id"),
                    rs.getInt("quantity"),
                    rs.getBigDecimal("line_total")
                );

                items.add(item);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return items;
}
// GET ITEMS BY PRODUCT ID
public List<SaleItem> getItemsByProductId(int productId) {

    List<SaleItem> items = new ArrayList<>();

    String sql = "SELECT * FROM sale_items WHERE product_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, productId);

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                SaleItem item = new SaleItem(
                    rs.getInt("sale_id"),
                    rs.getInt("product_id"),
                    rs.getInt("quantity"),
                    rs.getBigDecimal("line_total")
                );

                items.add(item);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return items;
}
// GET ALL SALE ITEMS
public List<SaleItem> getAllSaleItems() {

    List<SaleItem> items = new ArrayList<>();

    String sql = "SELECT * FROM sale_items";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            SaleItem item = new SaleItem(
                rs.getInt("sale_id"),
                rs.getInt("product_id"),
                rs.getInt("quantity"),
                rs.getBigDecimal("line_total")
            );

            items.add(item);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return items;
}
// INSERT SALE ITEM WITH SHARED CONNECTION
public void insertSaleItem(Connection conn, SaleItem item) throws SQLException {

    String sql = "INSERT INTO sale_items " +
            "(sale_id, product_id, quantity, line_total) " +
            "VALUES (?, ?, ?, ?)";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, item.getSaleId());
        stmt.setInt(2, item.getProductId());
        stmt.setInt(3, item.getQuantity());
        stmt.setBigDecimal(4, item.getLineTotal());

        stmt.executeUpdate();
    }
}
}
