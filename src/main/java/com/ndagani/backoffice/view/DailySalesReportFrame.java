package com.ndagani.backoffice.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DailySalesReportFrame extends JFrame {

    private JSpinner dateSpinner;
    private JButton loadButton;
    private JProgressBar progressBar;
    private JTable reportTable;
    private DefaultTableModel tableModel;

    public DailySalesReportFrame() {

        setTitle("Daily Sales Report");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // DATE SELECTION
        JPanel topPanel = new JPanel();

        dateSpinner = new JSpinner(
            new SpinnerDateModel()
        );

        dateSpinner.setEditor(
            new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd")
        );

        loadButton = new JButton("Load Report");

        topPanel.add(new JLabel("Select Date:"));
        topPanel.add(dateSpinner);
        topPanel.add(loadButton);

        add(topPanel, BorderLayout.NORTH);

        // REPORT TABLE
        String[] columns = {
            "Product Name",
            "Quantity Sold",
            "Amount Earned"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        reportTable = new JTable(tableModel);

        add(new JScrollPane(reportTable), BorderLayout.CENTER);

        // PROGRESS BAR
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);

        add(progressBar, BorderLayout.SOUTH);
    }

    public JSpinner getDateSpinner() {
        return dateSpinner;
    }

    public JButton getLoadButton() {
        return loadButton;
    }

    public JProgressBar getProgressBar() {
        return progressBar;
    }

    public JTable getReportTable() {
        return reportTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}