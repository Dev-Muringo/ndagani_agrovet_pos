
package com.ndagani.dao;

import com.ndagani.config.DBConnection;
import com.ndagani.model.DailySalesReport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailySalesReportDAO {

    public List<DailySalesReport> getDailyReport(LocalDate date) {

        List<DailySalesReport> reports = new ArrayList<>();

        String sql =
            "SELECT p.name, " +
            "SUM(si.quantity) AS quantity_sold, " +
            "SUM(si.line_total) AS amount_earned " +
            "FROM sales s " +
            "JOIN sale_items si ON s.sale_id = si.sale_id " +
            "JOIN products p ON si.product_id = p.product_id " +
            "WHERE s.sale_time >= ? AND s.sale_time < ? " +
            "GROUP BY p.product_id, p.name " +
            "ORDER BY p.name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, java.sql.Timestamp.valueOf(date.atStartOfDay()));
            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(date.plusDays(1).atStartOfDay()));

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    DailySalesReport report = new DailySalesReport(
                        rs.getString("name"),
                        rs.getInt("quantity_sold"),
                        rs.getBigDecimal("amount_earned")
                    );

                    reports.add(report);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load daily sales report.", e);
        }

        return reports;
    }
}