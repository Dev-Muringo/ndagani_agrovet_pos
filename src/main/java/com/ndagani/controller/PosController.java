package com.ndagani.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

import com.ndagani.model.User;
import com.ndagani.controller.SalesController;

import java.io.IOException;

public class PosController {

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

    private User loggedInUser;

   public void setUser(User user) {

    this.loggedInUser = user;

    usernameLabel.setText("User: " + user.getUsername());

    String role = user.getRole().toUpperCase();

    // Everyone can sell
    newSaleButton.setDisable(false);

    // Only supervisors and administrators
    boolean isSupervisor = role.equals("SUPERVISOR");
    boolean isAdmin = role.equals("ADMIN");

    viewStockButton.setDisable(!isSupervisor && !isAdmin);

    syncButton.setDisable(!isSupervisor && !isAdmin);

    // Only administrators
    backOfficeButton.setDisable(!isAdmin);
}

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
    @FXML
private VBox contentArea;
@FXML
private void handleNewSale() {

    try {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/fxml/sales.fxml")
        );

        Parent salesView = loader.load();

        // Get the SalesController
        SalesController salesController = loader.getController();

        // Pass the logged-in user
        salesController.setUser(loggedInUser);

        contentArea.getChildren().setAll(salesView);

        VBox.setVgrow(salesView, javafx.scene.layout.Priority.ALWAYS);

    } catch (IOException e) {

        e.printStackTrace();
    }
}
}