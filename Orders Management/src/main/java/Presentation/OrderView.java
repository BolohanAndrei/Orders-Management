package Presentation;

import BusinessLogic.ClientBLL;
import BusinessLogic.ProductBLL;
import BusinessLogic.OrderBLL;
import Model.Client;
import Model.Product;
import Model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;

/**
 * OrderView is a GUI class that provides a user interface for placing orders.
 * It allows users to select clients and products, specify quantities, and place orders.
 */
class OrderView extends JPanel {
    /**
     * The OrderBLL instance used to interact with the order database.
     * This instance is responsible for performing CRUD operations on orders.
     */
    private final OrderBLL orderService;
    private final ClientBLL clientService = new ClientBLL();
    private final ProductBLL productService = new ProductBLL();

    private final JComboBox<Integer> clientBox = new JComboBox<>();
    private final JComboBox<Integer> productBox = new JComboBox<>();
    private final JTextField quantityField = new JTextField();
    private final JTextArea billArea = new JTextArea();
    private final JLabel stockLabel = new JLabel("Remaining Stock: ");

    /**
     * Constructor for OrderView.
     * Initializes the GUI components and sets up the layout.
     *
     * @param connection The database connection to be used by the OrderBLL.
     */
    public OrderView(Connection connection) {
        this.orderService = new OrderBLL(connection);

        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        inputPanel.add(new JLabel("Client ID:"));
        inputPanel.add(clientBox);
        inputPanel.add(new JLabel("Product ID:"));
        inputPanel.add(productBox);
        inputPanel.add(stockLabel);
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);

        JButton orderBtn = new JButton("Place Order");
        orderBtn.addActionListener(this::handleOrder);
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshComboBoxes());
        inputPanel.add(orderBtn);
        inputPanel.add(refreshBtn);

        add(inputPanel, BorderLayout.NORTH);
        billArea.setEditable(false);
        add(new JScrollPane(billArea), BorderLayout.CENTER);

        productBox.addItemListener(this::updateStockLabel);
        refreshComboBoxes();
    }

    /**
     * Refreshes the client and product combo boxes with the latest data from the database.
     */
    private void refreshComboBoxes() {
        clientBox.removeAllItems();
        productBox.removeAllItems();
        for (Client c : clientService.getAllClients()) clientBox.addItem(c.getId());
        for (Product p : productService.getAllProducts()) productBox.addItem(p.getId());
        updateStockLabel(null);
    }

    /**
     * Updates the stock label based on the selected product in the product combo box.
     *
     * @param e The ItemEvent triggered by the product combo box selection.
     */
    private void updateStockLabel(ItemEvent e) {
        if (productBox.getSelectedItem() != null) {
            int productId = (Integer) productBox.getSelectedItem();
            Product product = productService.getProductById(productId);
            if (product != null) {
                stockLabel.setText("Remaining Stock: " + product.getStock());
            }
        }
    }

    /**
     * Handles the action of placing an order.
     * Retrieves the input from the text fields and calls the order service to place the order.
     *
     * @param e The ActionEvent triggered by the button click.
     */
    private void handleOrder(ActionEvent e) {
        try {
            int clientId = (Integer) clientBox.getSelectedItem();
            int productId = (Integer) productBox.getSelectedItem();
            int quantity = Integer.parseInt(quantityField.getText());
            Order order = new Order(0, clientId, productId, quantity, LocalDateTime.now());
            orderService.placeOrder(order);
            billArea.setText("Order placed successfully!");
            refreshComboBoxes();
        } catch (Exception ex) {
            billArea.setText("Order failed: " + ex.getMessage());
        }
    }
}