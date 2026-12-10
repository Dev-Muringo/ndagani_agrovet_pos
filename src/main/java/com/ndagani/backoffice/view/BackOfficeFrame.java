
package com.ndagani.backoffice.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class BackOfficeFrame extends JFrame {

    // PRODUCT FORM FIELDS
    private JTextField nameField;
    private JTextField categoryField;
    private JTextField priceField;
    private JTextField stockField;
    private JTextField reorderField;

    // BUTTONS
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JMenuItem dailyReportItem;

    // PRODUCT TABLE
    private JTable productTable;
    private DefaultTableModel tableModel;

    public BackOfficeFrame() {

        setTitle("Ndagani Agrovet - Back Office");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // MENU BAR
        JMenuBar menuBar = new JMenuBar();

        JMenu productMenu = new JMenu("Products");
        JMenu reportMenu = new JMenu("Reports");
        dailyReportItem = new JMenuItem("Daily Sales Report");
reportMenu.add(dailyReportItem);

        menuBar.add(productMenu);
        menuBar.add(reportMenu);

        setJMenuBar(menuBar);

        // PRODUCT FORM
        JPanel productForm = new JPanel(
            new GridLayout(5, 2, 10, 10)
        );

        nameField = new JTextField();
        categoryField = new JTextField();
        priceField = new JTextField();
        stockField = new JTextField();
        reorderField = new JTextField();

        productForm.add(new JLabel("Product Name:"));
        productForm.add(nameField);

        productForm.add(new JLabel("Category:"));
        productForm.add(categoryField);

        productForm.add(new JLabel("Unit Price:"));
        productForm.add(priceField);

        productForm.add(new JLabel("Stock:"));
        productForm.add(stockField);

        productForm.add(new JLabel("Reorder Level:"));
        productForm.add(reorderField);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();

        addButton = new JButton("Add Product");
        editButton = new JButton("Edit Product");
        deleteButton = new JButton("Delete Product");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        // TOP PANEL
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(productForm, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // PRODUCT TABLE
        String[] columns = {
            "ID",
            "Product Name",
            "Category",
            "Unit Price",
            "Stock",
            "Reorder Level"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);

        // CUSTOM TABLE CELL RENDERER
DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {

        Component component = super.getTableCellRendererComponent(
            table, value, isSelected, hasFocus, row, column
        );

        // RESET COLOUR
        component.setForeground(
            isSelected ? table.getSelectionForeground()
                       : table.getForeground()
        );

        // FORMAT PRICE
        if (column == 3 && value instanceof BigDecimal) {

            NumberFormat format =
                NumberFormat.getNumberInstance(Locale.US);

            format.setMinimumFractionDigits(2);
            format.setMaximumFractionDigits(2);

            setText("KES " + format.format(value));
        }

        // HIGHLIGHT LOW STOCK
        if (column == 4) {

            int stock = ((Number) table.getValueAt(row, 4)).intValue();

            int reorderLevel =
                ((Number) table.getValueAt(row, 5)).intValue();

            if (stock <= reorderLevel && !isSelected) {
                component.setForeground(Color.RED);
            }
        }

        return component;
    }
};

// APPLY RENDERER TO ALL COLUMNS
for (int column = 0; column < productTable.getColumnCount(); column++) {

    productTable.getColumnModel()
        .getColumn(column)
        .setCellRenderer(renderer);
}

        add(new JScrollPane(productTable), BorderLayout.CENTER);
    }

    // GETTERS FOR CONTROLLER

    public JTextField getNameField() {
        return nameField;
    }

    public JTextField getCategoryField() {
        return categoryField;
    }

    public JTextField getPriceField() {
        return priceField;
    }

    public JTextField getStockField() {
        return stockField;
    }

    public JTextField getReorderField() {
        return reorderField;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JTable getProductTable() {
        return productTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
public JMenuItem getDailyReportItem() {
    return dailyReportItem;
}
}