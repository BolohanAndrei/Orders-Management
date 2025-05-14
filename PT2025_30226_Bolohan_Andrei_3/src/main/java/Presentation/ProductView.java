package Presentation;

import BusinessLogic.ProductBLL;
import Model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.util.List;

/**
 * ProductView is a GUI class that provides a user interface for managing products.
 * It allows users to add, update, and delete products from the database.
 */
public class ProductView extends JPanel {
    /**
     * The ProductBLL instance used to interact with the product database.
     * This instance is responsible for performing CRUD operations on products.
     */
    private final ProductBLL productService = new ProductBLL();
    private final JTable productTable;
    private final DefaultTableModel tableModel;
    private final JTextField nameField, priceField, stockField;

    /**
     * Constructor for ProductView.
     * Initializes the GUI components and sets up the layout.
     */
    public ProductView() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Price", "Stock"}, 0);
        productTable = new JTable(tableModel);
        add(new JScrollPane(productTable), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(5, 2));
        nameField = new JTextField();
        priceField = new JTextField();
        stockField = new JTextField();
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Price:"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Stock:"));
        formPanel.add(stockField);

        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(this::handleAdd);
        JButton updateBtn = new JButton("Update");
        updateBtn.addActionListener(this::handleUpdate);
        JButton deleteBtn = new JButton("Delete");
        deleteBtn.addActionListener(this::handleDelete);
        formPanel.add(addBtn);
        formPanel.add(updateBtn);
        formPanel.add(deleteBtn);

        add(formPanel, BorderLayout.SOUTH);
        refreshTable();
    }

    /**
     * Handles the action of adding a new product.
     *
     * @param e The ActionEvent triggered by the button click.
     */
    private void handleAdd(ActionEvent e) {
        try {
            Product product = new Product(0, nameField.getText(), new BigDecimal(priceField.getText()), Integer.parseInt(stockField.getText()));
            productService.addProduct(product);
            refreshTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding product: " + ex.getMessage());
        }
    }

    /**
     * Handles the action of updating an existing product.
     *
     * @param e The ActionEvent triggered by the button click.
     */
    private void handleUpdate(ActionEvent e) {
        try {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a product to update.");
                return;
            }
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            Product product = new Product(id, nameField.getText(), new BigDecimal(priceField.getText()), Integer.parseInt(stockField.getText()));
            productService.updateProduct(product);
            refreshTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating product: " + ex.getMessage());
        }
    }

    /**
     * Handles the action of deleting a product.
     *
     * @param e The ActionEvent triggered by the button click.
     */
    private void handleDelete(ActionEvent e) {
        try {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a product to delete.");
                return;
            }
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            productService.deleteProduct(id);
            refreshTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting product: " + ex.getMessage());
        }
    }

    /**
     * Refreshes the product table with the latest data from the database.
     */
    private void refreshTable() {
        List<Product> products = productService.getAllProducts();
        tableModel.setRowCount(0);
        for (Product product : products) {
            tableModel.addRow(new Object[]{product.getId(), product.getName(), product.getPrice(), product.getStock()});
        }
    }
}