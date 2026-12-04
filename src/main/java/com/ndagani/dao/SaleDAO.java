package com.ndagani.dao;

import com.ndagani.config.DBConnection;
import com.ndagani.model.Sale;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class SaleDAO {
// GET ALL SALES
public List<Sale> getAllSales() {

    List<Sale> sales = new ArrayList<>();

    String sql = "SELECT * FROM sales";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            Sale sale = new Sale(
                rs.getInt("sale_id"),
                rs.getInt("user_id"),
                rs.getTimestamp("sale_time").toLocalDateTime(),
                rs.getString("payment_method"),
                rs.getString("mpesa_code"),
                rs.getBigDecimal("total")
            );

            sales.add(sale);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return sales;
}
// GET SALE BY ID
public Sale getSaleById(int saleId) {

    String sql = "SELECT * FROM sales WHERE sale_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, saleId);

        try (ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {

                return new Sale(
                    rs.getInt("sale_id"),
                    rs.getInt("user_id"),
                    rs.getTimestamp("sale_time").toLocalDateTime(),
                    rs.getString("payment_method"),
                    rs.getString("mpesa_code"),
                    rs.getBigDecimal("total")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
// GET SALES BY USER ID
public List<Sale> getSalesByUserId(int userId) {

    List<Sale> sales = new ArrayList<>();

    String sql = "SELECT * FROM sales WHERE user_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, userId);

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Sale sale = new Sale(
                    rs.getInt("sale_id"),
                    rs.getInt("user_id"),
                    rs.getTimestamp("sale_time").toLocalDateTime(),
                    rs.getString("payment_method"),
                    rs.getString("mpesa_code"),
                    rs.getBigDecimal("total")
                );

                sales.add(sale);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return sales;
}
// INSERT SALE WITH SHARED CONNECTION
public int insertSale(Connection conn, Sale sale) throws SQLException {

    String sql = 
       " INSERT INTO sales" +
      " (user_id, sale_time, payment_method, mpesa_code, total)"
        + "VALUES (?, ?, ?, ?, ?) ";

    try (PreparedStatement stmt = conn.prepareStatement(
            sql, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setInt(1, sale.getUserId());
        stmt.setTimestamp(2,
            java.sql.Timestamp.valueOf(sale.getSaleTime()));
        stmt.setString(3, sale.getPaymentMethod());
        stmt.setString(4, sale.getMpesaCode());
        stmt.setBigDecimal(5, sale.getTotal());

        stmt.executeUpdate();

        try (ResultSet rs = stmt.getGeneratedKeys()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }
    }

    throw new SQLException("Creating sale failed. No sale ID returned.");
}
}

