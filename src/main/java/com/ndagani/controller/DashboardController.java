package com.ndagani.controller;

import com.ndagani.dao.SaleDAO;
import com.ndagani.model.Product;
import com.ndagani.model.User;
import com.ndagani.service.ProductService;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DashboardController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label salesLabel;

    @FXML
    private Label productsLabel;

    @FXML
    private Label lowStockLabel;

    @FXML
    private Label transactionsLabel;

    private final ProductService productService = new ProductService();
    private final SaleDAO saleDAO = new SaleDAO();

    @FXML
    public void initialize() {
        loadDashboardData();
    }

    public void setUser(User user) {
        welcomeLabel.setText("Welcome, " + user.getUsername());
    }

    private void loadDashboardData() {

        LocalDate today = LocalDate.now();

        // TODAY'S SALES
        BigDecimal dailySales = saleDAO.getDailySalesTotal(today);

        salesLabel.setText(
                "KES " + String.format("%,.2f", dailySales)
        );

        // TOTAL PRODUCTS
        List<Product> products = productService.getAllProducts();

        productsLabel.setText(String.valueOf(products.size()));

        // LOW STOCK PRODUCTS
        int lowStockCount = productService.getLowStockProducts().size();

        lowStockLabel.setText(String.valueOf(lowStockCount));

        // TODAY'S TRANSACTIONS
        int transactionCount = saleDAO.getDailySalesCount(today);

        transactionsLabel.setText(String.valueOf(transactionCount));
    }
}