package Presentation;

import BusinessLogic.ClientBLL;
import Connection.ConnectionFactory;
import Model.Client;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * ClientView is a GUI class that provides a user interface for managing clients.
 * It allows users to add, update, and delete clients from the database.
 */
public class ClientView extends JPanel {
    /**
     * The ClientBLL instance used to interact with the client database.
     * This instance is responsible for performing CRUD operations on clients.
     */
    private final ClientBLL clientService;
    private final JTable clientTable;
    private final DefaultTableModel tableModel;
    private final JTextField nameField, emailField, phoneField;

    /**
     * Constructor for ClientView.
     * Initializes the GUI components and sets up the layout.
     */
    public ClientView() {
        clientService = new ClientBLL();

        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Email", "Phone"}, 0);
        clientTable = new JTable(tableModel);
        add(new JScrollPane(clientTable), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(5, 2));
        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);
        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);
        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(this::handleAdd);
        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(this::handleUpdate);
        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(this::handleDelete);

        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);

        add(formPanel, BorderLayout.SOUTH);
        refreshTable();
    }

    /**
     * Handles the action of adding a new client.
     * Retrieves the input from the text fields and calls the client service to add the client.
     *
     * @param e The ActionEvent triggered by the button click.
     */
    private void handleAdd(ActionEvent e) {
        try {
            Client client = new Client(0, nameField.getText(), emailField.getText(), phoneField.getText());
            clientService.addClient(client);
            refreshTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding client: " + ex.getMessage());
        }
    }

    /**
     * Handles the action of updating an existing client.
     * Retrieves the selected client from the table and updates its information.
     *
     * @param e The ActionEvent triggered by the button click.
     */
    private void handleUpdate(ActionEvent e) {
        try {
            int selectedRow = clientTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a client to update.");
                return;
            }
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            Client client = new Client(id, nameField.getText(), emailField.getText(), phoneField.getText());
            clientService.updateClient(client);
            refreshTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating client: " + ex.getMessage());
        }
    }

    /**
     * Handles the action of deleting a client.
     * Retrieves the selected client from the table and deletes it from the database.
     *
     * @param e The ActionEvent triggered by the button click.
     */
    private void handleDelete(ActionEvent e) {
        try {
            int selectedRow = clientTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a client to delete.");
                return;
            }
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            clientService.deleteClient(id);
            refreshTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting client: " + ex.getMessage());
        }
    }

    /**
     * Refreshes the client table by retrieving the latest data from the database.
     * Clears the existing rows and adds new rows with updated client information.
     */
    private void refreshTable() {
        List<Client> clients = clientService.getAllClients();
        tableModel.setRowCount(0);
        for (Client client : clients) {
            tableModel.addRow(new Object[]{client.getId(), client.getName(), client.getEmail(), client.getPhone()});
        }
    }
    /**
     * Main method to run the ClientView application.
     * Sets up the JFrame and adds the ClientView panel to it.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Management App");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            JTabbedPane tabbedPane = new JTabbedPane();
            tabbedPane.addTab("Clients", new ClientView());
            tabbedPane.addTab("Products", new ProductView());
            tabbedPane.addTab("Orders", new OrderView(ConnectionFactory.getConnection()));

            frame.add(tabbedPane);
            frame.setVisible(true);
        });
    }
}