package com.ndagani.controller;

import com.ndagani.service.HeadOfficeSyncResult;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class SyncController {

    // FXML LABELS
    @FXML
    private Label connectionLabel;

    @FXML
    private Label branchLabel;

    @FXML
    private Label updatesLabel;

    @FXML
    private Label totalLabel;

    @FXML
    private Label statusLabel;

    // DISPLAY SYNCHRONIZATION RESULTS
    public void setResult(HeadOfficeSyncResult result) {

        connectionLabel.setText("Connected");

        branchLabel.setText(result.getBranchCode());

        updatesLabel.setText(
            String.valueOf(result.getUpdatesReceived())
        );

        totalLabel.setText(
            "KES " + String.format(
                "%,.2f",
                result.getDailyTotal()
            )
        );

        statusLabel.setText("Successful");
    }
}