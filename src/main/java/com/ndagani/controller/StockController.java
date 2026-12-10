package com.ndagani.controller;

import com.ndagani.model.Product;
import com.ndagani.service.ProductService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.beans.property.ReadOnlyStringWrapper;

import java.util.List;

public class StockController {

    private final ProductService productService = new ProductService();

    @FXML
    private TextField searchField;

    @FXML
    private TableView<Product> stockTable;

    @FXML
    private TableColumn<Product, String> nameColumn;

    @FXML
    private TableColumn<Product, String> categoryColumn;

    @FXML
    private TableColumn<Product, String> priceColumn;

    @FXML
    private TableColumn<Product, Integer> stockColumn;

    @FXML
    private TableColumn<Product, Integer> reorderColumn;

    @FXML
    private TableColumn<Product, String> statusColumn;

    @FXML
    private Label summaryLabel;

    @FXML
    public void initialize() {

        nameColumn.setCellValueFactory(
                data -> new ReadOnlyStringWrapper(data.getValue().getName()));

        categoryColumn.setCellValueFactory(
                data -> new ReadOnlyStringWrapper(data.getValue().getCategory()));

        priceColumn.setCellValueFactory(
                data -> new ReadOnlyStringWrapper(
                        "KES " + data.getValue().getUnitPrice()));

        stockColumn.setCellValueFactory(
                data -> new javafx.beans.property.ReadOnlyObjectWrapper<>(
                        data.getValue().getStock()));

        reorderColumn.setCellValueFactory(
                data -> new javafx.beans.property.ReadOnlyObjectWrapper<>(
                        data.getValue().getReorderLevel()));

        statusColumn.setCellValueFactory(data -> {

            Product product = data.getValue();

            String status;

            if (product.getStock() == 0) {
                status = "Out of Stock";
            } else if (product.getStock() <= product.getReorderLevel()) {
                status = "Low Stock";
            } else {
                status = "In Stock";
            }

            return new ReadOnlyStringWrapper(status);
        });

        loadProducts();
    }

    private void loadProducts() {

        List<Product> products = productService.getAllProducts();

        ObservableList<Product> data =
                FXCollections.observableArrayList(products);

        stockTable.setItems(data);

        summaryLabel.setText("Total Products: " + products.size());
    }

    @FXML
    private void handleRefresh() {
        searchField.clear();
        loadProducts();
    }

    @FXML
    private void handleSearch() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            loadProducts();
            return;
        }

        List<Product> products =
                productService.searchProducts(keyword);

        stockTable.setItems(
                FXCollections.observableArrayList(products));

        summaryLabel.setText("Search Results: " + products.size());
    }
}