package com.ndagani.backoffice.controller;

import com.ndagani.backoffice.view.BackOfficeFrame;
import com.ndagani.backoffice.view.DailySalesReportFrame;
import com.ndagani.model.Product;
import com.ndagani.service.ProductService;

import javax.swing.JOptionPane;
import java.math.BigDecimal;
import java.util.List;

public class ProductController {

    private final BackOfficeFrame view;
    private final ProductService productService;

    public ProductController(BackOfficeFrame view) {

        this.view = view;
        this.productService = new ProductService();

        // LOAD PRODUCTS
        loadProducts();

        // ADD BUTTON EVENT
        view.getAddButton().addActionListener(e -> addProduct());

        // EDIT BUTTON EVENT
        view.getEditButton().addActionListener(e -> editProduct());

        // DELETE BUTTON EVENT
        view.getDeleteButton().addActionListener(e -> deleteProduct());

        // LOAD SELECTED PRODUCT INTO FORM
        view.getProductTable().getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {

                    int selectedRow =
                        view.getProductTable().getSelectedRow();

                    if (selectedRow != -1) {

                        int modelRow = view.getProductTable()
                            .convertRowIndexToModel(selectedRow);

                        view.getNameField().setText(
                            view.getTableModel()
                                .getValueAt(modelRow, 1).toString()
                        );

                        view.getCategoryField().setText(
                            view.getTableModel()
                                .getValueAt(modelRow, 2).toString()
                        );

                        view.getPriceField().setText(
                            view.getTableModel()
                                .getValueAt(modelRow, 3).toString()
                        );

                        view.getStockField().setText(
                            view.getTableModel()
                                .getValueAt(modelRow, 4).toString()
                        );

                        view.getReorderField().setText(
                            view.getTableModel()
                                .getValueAt(modelRow, 5).toString()
                        );
                    }
                }
            });

        // OPEN DAILY SALES REPORT
        view.getDailyReportItem().addActionListener(e -> {

            DailySalesReportFrame reportFrame =
                new DailySalesReportFrame();

            new DailySalesReportController(reportFrame);

            reportFrame.setVisible(true);
        });
    }

    // LOAD PRODUCTS INTO TABLE
    private void loadProducts() {

        view.getTableModel().setRowCount(0);

        List<Product> products = productService.getAllProducts();

        for (Product product : products) {

            view.getTableModel().addRow(new Object[]{
                product.getProductId(),
                product.getName(),
                product.getCategory(),
                product.getUnitPrice(),
                product.getStock(),
                product.getReorderLevel()
            });
        }
    }

    // ADD PRODUCT
    private void addProduct() {

        try {

            String name = view.getNameField().getText().trim();
            String category = view.getCategoryField().getText().trim();

            BigDecimal price = new BigDecimal(
                view.getPriceField().getText().trim()
            );

            int stock = Integer.parseInt(
                view.getStockField().getText().trim()
            );

            int reorderLevel = Integer.parseInt(
                view.getReorderField().getText().trim()
            );

            Product product = new Product(
                0, name, category, price, stock, reorderLevel
            );

            productService.addProduct(product);

            JOptionPane.showMessageDialog(
                view, "Product added successfully!"
            );

            loadProducts();
            clearForm();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                view,
                "Enter valid numbers for price, stock and reorder level."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(view, e.getMessage());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                view,
                "Unable to add product: " + e.getMessage()
            );
        }
    }

    // EDIT PRODUCT
    private void editProduct() {

        int selectedRow = view.getProductTable().getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                view, "Please select a product to edit."
            );

            return;
        }

        try {

            int modelRow = view.getProductTable()
                .convertRowIndexToModel(selectedRow);

            int productId = (int) view.getTableModel()
                .getValueAt(modelRow, 0);

            String name = view.getNameField().getText().trim();
            String category = view.getCategoryField().getText().trim();

            BigDecimal price = new BigDecimal(
                view.getPriceField().getText().trim()
            );

            int stock = Integer.parseInt(
                view.getStockField().getText().trim()
            );

            int reorderLevel = Integer.parseInt(
                view.getReorderField().getText().trim()
            );

            Product product = new Product(
                productId, name, category, price, stock, reorderLevel
            );

            productService.updateProduct(product);

            JOptionPane.showMessageDialog(
                view, "Product updated successfully!"
            );

            loadProducts();
            clearForm();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                view,
                "Enter valid numbers for price, stock and reorder level."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                view,
                "Unable to update product: " + e.getMessage()
            );
        }
    }

    // DELETE PRODUCT
    private void deleteProduct() {

        int selectedRow = view.getProductTable().getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                view, "Please select a product to delete."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            view,
            "Are you sure you want to delete this product?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int modelRow = view.getProductTable()
                .convertRowIndexToModel(selectedRow);

            int productId = (int) view.getTableModel()
                .getValueAt(modelRow, 0);

            productService.deleteProduct(productId);

            JOptionPane.showMessageDialog(
                view, "Product deleted successfully!"
            );

            loadProducts();
            clearForm();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                view,
                "Unable to delete product: " + e.getMessage()
            );
        }
    }

    // CLEAR FORM
    private void clearForm() {

        view.getNameField().setText("");
        view.getCategoryField().setText("");
        view.getPriceField().setText("");
        view.getStockField().setText("");
        view.getReorderField().setText("");
    }
}