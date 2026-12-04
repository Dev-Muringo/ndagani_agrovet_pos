package com.ndagani.dao;

import com.ndagani.config.DBConnection;
import com.ndagani.model.Sale;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
}

