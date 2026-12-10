package com.ndagani.controller;

import com.ndagani.model.User;
import com.ndagani.service.HeadOfficeSyncResult;
import com.ndagani.service.HeadOfficeSyncService;
import com.ndagani.backoffice.BackOfficeApp;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.rmi.RemoteException;
import java.time.LocalDate;

public class PosController {

    // FXML COMPONENTS
    @FXML
    private Label usernameLabel;

    @FXML
    private Button newSaleButton;

    @FXML
    private Button viewStockButton;

    @FXML
    private Button syncButton;

    @FXML
    private Button backOfficeButton;

    @FXML
    private VBox contentArea;

    // OPEN SWING BACK OFFICE
   @FXML
   private void handleBackOffice() {

    BackOfficeApp.open();
}

    // LOGGED-IN USER
    private User loggedInUser;

    // SET USER AND ROLE PERMISSIONS
    public void setUser(User user) {

        this.loggedInUser = user;

        usernameLabel.setText("User: " + user.getUsername());

        String role = user.getRole().toUpperCase();

        boolean isSupervisor = role.equals("SUPERVISOR");
        boolean isAdmin = role.equals("ADMIN");

        newSaleButton.setDisable(false);
        viewStockButton.setDisable(!isSupervisor && !isAdmin);
        syncButton.setDisable(!isSupervisor && !isAdmin);
        backOfficeButton.setDisable(!isAdmin);

          showDashboard();
    }
// SHOW DASHBOARD
private void showDashboard() {

    try {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/dashboard.fxml")
        );

        Parent dashboardView = loader.load();

        DashboardController dashboardController = loader.getController();

        dashboardController.setUser(loggedInUser);

        contentArea.getChildren().setAll(dashboardView);

        VBox.setVgrow(
                dashboardView,
                javafx.scene.layout.Priority.ALWAYS
        );

    } catch (IOException e) {
        e.printStackTrace();
    }
}
    // LOGOUT
    @FXML
    private void handleLogout() {

        try {

            Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/login.fxml")
            );

            Stage stage = (Stage) usernameLabel.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Ndagani Agrovet - Login");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // OPEN SALES SCREEN
    @FXML
    private void handleNewSale() {

        try {

            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/sales.fxml")
            );

            Parent salesView = loader.load();

            SalesController salesController = loader.getController();

            salesController.setUser(loggedInUser);

            contentArea.getChildren().setAll(salesView);

            VBox.setVgrow(
                salesView,
                javafx.scene.layout.Priority.ALWAYS
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // SYNCHRONIZE WITH HEAD OFFICE
    @FXML
    private void handleSync() {

        HeadOfficeSyncService syncService =
                new HeadOfficeSyncService();

        Task<HeadOfficeSyncResult> syncTask =
                new Task<HeadOfficeSyncResult>() {

            @Override
            protected HeadOfficeSyncResult call() throws Exception {

                return syncService.synchronize(
                    "NDAGANI-001",
                    LocalDate.now()
                );
            }
        };

        // SUCCESSFUL SYNCHRONIZATION
        syncTask.setOnSucceeded(event -> {

            try {

                HeadOfficeSyncResult result = syncTask.getValue();

                FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/sync.fxml")
                );

                Parent syncView = loader.load();

                SyncController syncController = loader.getController();

                syncController.setResult(result);

                contentArea.getChildren().setAll(syncView);

                VBox.setVgrow(
                    syncView,
                    javafx.scene.layout.Priority.ALWAYS
                );

            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // FAILED SYNCHRONIZATION
        syncTask.setOnFailed(event -> {

            Throwable error = syncTask.getException();

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Synchronization Failed");
            alert.setHeaderText(null);

            if (error instanceof RemoteException ||
                error instanceof java.rmi.ConnectException ||
                error instanceof java.rmi.ConnectIOException) {

                alert.setContentText("Head Office offline");

            } else {

                alert.setContentText(
                    "Synchronization failed: " + error.getMessage()
                );
            }

            alert.showAndWait();
        });

        // RUN TASK IN BACKGROUND
        Thread thread = new Thread(syncTask);

        thread.setDaemon(true);

        thread.start();
    }

    @FXML
private void handleViewStock() {

    try {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/stock.fxml")
        );

        Parent stockView = loader.load();

        contentArea.getChildren().setAll(stockView);

        VBox.setVgrow(
                stockView,
                javafx.scene.layout.Priority.ALWAYS
        );

    } catch (IOException e) {
        e.printStackTrace();
    }
}
}