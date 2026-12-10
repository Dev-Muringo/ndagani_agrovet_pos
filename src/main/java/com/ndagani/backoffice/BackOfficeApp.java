package com.ndagani.backoffice;

import com.ndagani.backoffice.view.BackOfficeFrame;
import com.ndagani.backoffice.controller.ProductController;

import javax.swing.SwingUtilities;

public class BackOfficeApp {

    // OPEN SWING BACK OFFICE
    public static void open() {

        SwingUtilities.invokeLater(() -> {

            // CREATE WINDOW
            BackOfficeFrame frame = new BackOfficeFrame();

            // CONNECT CONTROLLER
            new ProductController(frame);

            // DISPLAY WINDOW
            frame.setVisible(true);
        });
    }

    public static void main(String[] args) {
        open();
    }
}