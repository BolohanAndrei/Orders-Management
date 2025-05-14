package BusinessLogic;

import DataAccess.ClientDAO;
import Model.Client;

import java.util.List;

/**
 * ClientBLL is a business logic layer class that manages client-related operations.
 * It interacts with the ClientDAO to perform CRUD operations on clients.
 */
public class ClientBLL {
    /**
     * The ClientDAO instance used to interact with the client database.
     */
    private final ClientDAO clientDAO;

    /**
     * Constructor for ClientBLL.
     * Initializes the ClientDAO instance.
     */
    public ClientBLL() {
        this.clientDAO = new ClientDAO();
    }

    /**
     * Adds a new client to the database.
     *
     * @param client The Client object to be added.
     */
    public void addClient(Client client) {
        clientDAO.insert(client);
    }

    /**
     * Updates an existing client in the database.
     *
     * @param client The Client object with updated information.
     */
    public void updateClient(Client client) {
        clientDAO.update(client);
    }

    /**
     * Deletes a client from the database.
     *
     * @param id The ID of the client to be deleted.
     */
    public void deleteClient(int id) {
        clientDAO.delete(id);
    }

    /**
     * Retrieves a client by its ID.
     *
     * @param id The ID of the client to be retrieved.
     * @return The Client object with the specified ID.
     */
    public Client getClientById(int id) {
        return clientDAO.findById(id);
    }

    /**
     * Retrieves all clients from the database.
     *
     * @return A list of all Client objects.
     */
    public List<Client> getAllClients() {
        return clientDAO.findAll();
    }
}
