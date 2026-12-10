package com.ndagani.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import com.ndagani.service.AuthService;
import com.ndagani.model.User;
import com.ndagani.controller.PosController;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {
     @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Label messageLabel;

    private final AuthService authService = new AuthService();

    @FXML
private void handleLogin() {

    String username = usernameField.getText();
    String password = passwordField.getText();

    try {
        User user = authService.authenticate(username, password);
failedAttempts = 0;

System.out.println("Logged in user: " + user.getUsername());
System.out.println("User role: " + user.getRole());

FXMLLoader loader = new FXMLLoader(
    getClass().getResource("/fxml/main.fxml")
);

Parent root = loader.load();

PosController posController = loader.getController();

posController.setUser(user);

Stage stage = (Stage) loginButton.getScene().getWindow();

stage.setScene(new Scene(root));
stage.setTitle("Ndagani Agrovet POS");
stage.show();

    } catch (IllegalArgumentException e) {
    failedAttempts++;
   messageLabel.setText(e.getMessage());

if (failedAttempts >= 3) {
    messageLabel.setText("Too many failed attempts. Wait 30 seconds.");
    startLockout();
}

    System.out.println("Failed attempts: " + failedAttempts);
}
catch (IOException e) {
    messageLabel.setText("Unable to open POS window."+ e.getMessage());
    e.printStackTrace();
}
       
}

private int failedAttempts = 0;
private Timeline lockoutTimeline;

private void startLockout() {

    loginButton.setDisable(true);

    lockoutTimeline = new Timeline(
        new KeyFrame(Duration.seconds(30), event -> {

            failedAttempts = 0;

            loginButton.setDisable(false);

            messageLabel.setText("You can now try logging in again.");
        })
    );

    lockoutTimeline.play();
}
}