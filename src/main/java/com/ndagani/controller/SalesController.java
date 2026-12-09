package com.ndagani.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

import java.math.BigDecimal;

import com.ndagani.model.CartItem;
import com.ndagani.model.Product;
import com.ndagani.model.User;
import com.ndagani.viewModel.POSViewModel;
import com.ndagani.dao.ProductDAO;
import com.ndagani.model.Sale;
import com.ndagani.model.SaleItem;
import com.ndagani.service.SaleService;

import java.time.LocalDateTime;import java.util.List;


import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;

import javafx.concurrent.Task;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.Alert;

import com.ndagani.payment.Payment;
import com.ndagani.payment.CashPayment;
import com.ndagani.payment.MpesaPayment;
import com.ndagani.payment.Receipt;


public class SalesController{

@FXML
private TextField searchField;

@FXML
private TextField quantityField;

@FXML
private ProgressIndicator searchProgress;

@FXML
private TableView<Product> productTable;

@FXML
private TableView<CartItem> cartTable;

@FXML
private Label totalLabel;

@FXML
private Button checkoutButton;

@FXML
private Button removeButton;

@FXML
private Button addToCartButton;

// PRODUCT TABLE COLUMNS

@FXML
private TableColumn<Product, Integer> idColumn;

@FXML
private TableColumn<Product, String> nameColumn;

@FXML
private TableColumn<Product, String> categoryColumn;

@FXML
private TableColumn<Product, BigDecimal> priceColumn;

@FXML
private TableColumn<Product, Integer> stockColumn;

@FXML
private TableColumn<Product, Integer> reorderColumn;


// CART TABLE COLUMNS


@FXML
private TableColumn<CartItem, String> cartNameColumn;

@FXML
private TableColumn<CartItem, Integer> quantityColumn;

@FXML
private TableColumn<CartItem, BigDecimal> cart_PriceColumn;

@FXML
private TableColumn<CartItem, BigDecimal> sub_totalColumn;

private final POSViewModel viewModel = new POSViewModel();

private final ProductDAO productDAO = new ProductDAO();

private final SaleService saleService = new SaleService();

@FXML
private ProgressIndicator checkoutProgress;

@FXML
private TextField mpesaCodeField;

@FXML private TextField cashReceivedField;

@FXML
private javafx.scene.control.ComboBox<String> paymentMethodCombo;

private User loggedInUser;

public void setUser(User user) {
    this.loggedInUser = user;
}
@FXML
public void initialize() {

    // CONNECT CART TO VIEWMODEL


    cartTable.setItems(viewModel.getCartItems());

    // CART TABLE COLUMNS

    // Product Name
    cartNameColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(
            cellData.getValue().getProduct().getName()
        )
    );

    // Quantity
    quantityColumn.setCellValueFactory(cellData ->
        new SimpleIntegerProperty(
            cellData.getValue().getQuantity()
        ).asObject()
    );

    // Unit Price
    cart_PriceColumn.setCellValueFactory(cellData ->
        new ReadOnlyObjectWrapper<>(
            cellData.getValue().getProduct().getUnitPrice()
        )
    );

    // Subtotal
    sub_totalColumn.setCellValueFactory(cellData ->
        new ReadOnlyObjectWrapper<>(
            cellData.getValue().getSubtotal()
        )
    );


    
    // TOTAL AMOUNT
    

    totalLabel.textProperty().bind(
        viewModel.totalProperty().asString("KES %.2f")
    );

    checkoutButton.disableProperty().bind(
        javafx.beans.binding.Bindings.isEmpty(
                viewModel.getCartItems()
        )
);

    
    // PRODUCT TABLE COLUMNS
    

    // Product ID
    idColumn.setCellValueFactory(cellData ->
        new SimpleIntegerProperty(
            cellData.getValue().getProductId()
        ).asObject()
    );

    // Product Name
    nameColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(
            cellData.getValue().getName()
        )
    );

    // Category
    categoryColumn.setCellValueFactory(cellData ->
        new SimpleStringProperty(
            cellData.getValue().getCategory()
        )
    );

    // Unit Price
    priceColumn.setCellValueFactory(cellData ->
        new ReadOnlyObjectWrapper<>(
            cellData.getValue().getUnitPrice()
        )
    );

    // Stock
    stockColumn.setCellValueFactory(cellData ->
        new SimpleIntegerProperty(
            cellData.getValue().getStock()
        ).asObject()
    );

    // Reorder Level
    reorderColumn.setCellValueFactory(cellData ->
        new SimpleIntegerProperty(
            cellData.getValue().getReorderLevel()
        ).asObject()
    );


    
    // LOAD PRODUCTS FROM DATABASE
    

    List<Product> products = productDAO.getAllProducts();

    productTable.getItems().setAll(products);

}
@FXML
private void handleAddToCart() {

    Product selectedProduct = productTable.getSelectionModel()
            .getSelectedItem();

    if (selectedProduct == null) {
        System.out.println("Please select a product first.");
        return;
    }

    // Validate quantity input
    int requestedQuantity;

    try {
        requestedQuantity = Integer.parseInt(
                quantityField.getText().trim()
        );

        if (requestedQuantity <= 0) {
            throw new NumberFormatException();
        }

    } catch (NumberFormatException e) {

        quantityField.getStyleClass().add("invalid-field");

        System.out.println("Enter a valid positive whole number.");
        return;
    }

    // Find existing cart item
    CartItem existingItem = null;

    for (CartItem item : viewModel.getCartItems()) {

        if (item.getProduct().getProductId()
                == selectedProduct.getProductId()) {

            existingItem = item;
            break;
        }
    }

    // Calculate total requested quantity
    int newQuantity = requestedQuantity;

    if (existingItem != null) {
        newQuantity += existingItem.getQuantity();
    }

    // Check stock availability
    if (newQuantity > selectedProduct.getStock()) {

        quantityField.getStyleClass().add("invalid-field");

        System.out.println("Quantity exceeds available stock.");
        return;
    }

    // Valid input
    quantityField.getStyleClass().removeAll("invalid-field");

    if (existingItem != null) {

        existingItem.setQuantity(newQuantity);

    } else {

        CartItem newItem = new CartItem(
                selectedProduct,
                requestedQuantity
        );

        viewModel.getCartItems().add(newItem);
    }

    cartTable.refresh();

    quantityField.clear();
}
@FXML
private void handleSearch() {

    String keyword = searchField.getText().trim();

    searchProgress.setVisible(true);
    searchProgress.setManaged(true);

    Task<List<Product>> searchTask = new Task<List<Product>>() {

        @Override
        protected List<Product> call() throws Exception {

            if (keyword.isEmpty()) {
                return productDAO.getAllProducts();
            }

            return productDAO.searchProducts(keyword);
        }
    }; // IMPORTANT: closes the Task

    // Search successful
    searchTask.setOnSucceeded(event -> {

        productTable.getItems().setAll(searchTask.getValue());

        searchProgress.setVisible(false);
        searchProgress.setManaged(false);
    });

    // Search failed
    searchTask.setOnFailed(event -> {

        searchProgress.setVisible(false);
        searchProgress.setManaged(false);

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Search Error");
        alert.setHeaderText("Unable to search products");
        alert.setContentText(
                searchTask.getException().getMessage()
        );
        alert.showAndWait();
    });

    // Run task in background
    Thread thread = new Thread(searchTask);
    thread.setDaemon(true);
    thread.start();
}
@FXML
private void handleRemoveItem() {

    CartItem selectedItem = cartTable.getSelectionModel()
            .getSelectedItem();

    if (selectedItem == null) {
        System.out.println("Please select an item to remove.");
        return;
    }

    viewModel.getCartItems().remove(selectedItem);

    cartTable.getSelectionModel().clearSelection();
}
@FXML
private void handleCheckout() {

    if (loggedInUser == null) {
        showCheckoutError("No logged-in cashier found.");
        return;
    }

    if (viewModel.getCartItems().isEmpty()) {
        showCheckoutError("Your cart is empty.");
        return;
    }

    String paymentMethod = paymentMethodCombo.getValue();

    if (paymentMethod == null) {
        showCheckoutError("Please select a payment method.");
        return;
    }

    // Create a reference to the abstract Payment class
    Payment payment;

    String mpesaCode = null;

    try {

        if (paymentMethod.equals("Cash")) {

            double cashReceived = Double.parseDouble(
                cashReceivedField.getText().trim()
            );

            payment = new CashPayment(cashReceived);

        } else {

            mpesaCode = mpesaCodeField.getText().trim();

            payment = new MpesaPayment(mpesaCode);
        }

    } catch (NumberFormatException e) {

        showCheckoutError("Please enter a valid cash amount.");
        return;

    } catch (IllegalArgumentException e) {

        showCheckoutError(e.getMessage());
        return;
    }

    // Create the sale
String databasePaymentMethod =
    paymentMethod.equals("Cash") ? "CASH" : "MPESA";

    Sale sale = new Sale(
        0,
        loggedInUser.getUserId(),
        LocalDateTime.now(),
        databasePaymentMethod,
        mpesaCode,
        viewModel.getTotal()
    );

    // Convert cart items into sale items
    List<SaleItem> saleItems = new java.util.ArrayList<>();

    for (CartItem item : viewModel.getCartItems()) {

        saleItems.add(new SaleItem(
            0,
            item.getProduct().getProductId(),
            item.getQuantity(),
            item.getSubtotal()
        ));
    }

    checkoutProgress.setVisible(true);
    checkoutProgress.setManaged(true);

    Task<Receipt> checkoutTask = new Task<Receipt>() {

        @Override
        protected Receipt call() throws Exception {

            // Process payment through the Payment reference
            Receipt receipt = payment.process(
                sale.getTotal().doubleValue()
            );

            // Save the sale and update stock
            saleService.processSale(sale, saleItems);

            return receipt;
        }
    };

    checkoutTask.setOnSucceeded(event -> {

        try {

            productTable.getItems().setAll(
                productDAO.getAllProducts()
            );

            viewModel.getCartItems().clear();

            paymentMethodCombo.getSelectionModel().clearSelection();
            cashReceivedField.clear();
            mpesaCodeField.clear();

            Receipt receipt = checkoutTask.getValue();

            checkoutProgress.setVisible(false);
            checkoutProgress.setManaged(false);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Checkout Successful");
            alert.setHeaderText("Sale completed successfully");

            alert.setContentText(
                "Receipt: " + receipt.getReceiptNumber() +
                "\nPayment Method: " + receipt.getPaymentMethod() +
                "\nTotal: KES " + sale.getTotal() +
                "\nAmount Received: KES " + receipt.getAmountPaid() +
                "\nChange: KES " + receipt.getChange()
            );

            alert.showAndWait();

        } catch (Exception e) {

            checkoutProgress.setVisible(false);
            checkoutProgress.setManaged(false);

            showCheckoutError(e.getMessage());
        }
    });

    checkoutTask.setOnFailed(event -> {

        checkoutProgress.setVisible(false);
        checkoutProgress.setManaged(false);

        showCheckoutError(
            checkoutTask.getException().getMessage()
        );
    });

    Thread thread = new Thread(checkoutTask);
    thread.setDaemon(true);
    thread.start();
}
private void showCheckoutError(String message) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Checkout Error");
    alert.setHeaderText("Unable to complete sale");
    alert.setContentText(message);
    alert.showAndWait();
}
}