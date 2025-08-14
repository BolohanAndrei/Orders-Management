package DataAccess;

import Model.Client;

/**
 * ClientDAO is a Data Access Object (DAO) class that provides an interface
 * for performing CRUD operations on Client objects in the database.
 * It extends the AbstractDAO class, which provides common database operations.
 */
public class ClientDAO extends AbstractDAO<Client>{
    /**
     * Constructor for ClientDAO.
     * Initializes the DAO with the Client class type.
     */
    public ClientDAO() {
        super();
    }
    /**
     * Inserts a new client into the database.
     *
     * @param client The Client object to be inserted.
     */
    public void insert(Client client) {
        super.insert(client);
    }
    /**
     * Retrieves a client by its ID.
     *
     * @param id The ID of the client to be retrieved.
     * @return The Client object with the specified ID.
     */
    public Client findById(int id) {
        return super.findById(id);
    }
    /**
     * Updates an existing client in the database.
     *
     * @param client The Client object with updated information.
     */
    public void update(Client client) {
        super.update(client);
    }
    /**
     * Deletes a client from the database.
     *
     * @param id The ID of the client to be deleted.
     */
    public void delete(int id) {
        super.delete(id);
    }
}
