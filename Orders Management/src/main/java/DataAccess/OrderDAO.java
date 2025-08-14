package DataAccess;

import Model.Order;

/**
 * OrderDAO is a Data Access Object (DAO) class that provides an interface to
 * perform CRUD operations on Order objects in the database.
 */
public class OrderDAO extends AbstractDAO<Order> {
    /**
     * Constructor for OrderDAO.
     * Initializes the DAO with the Order class type.
     */
    public OrderDAO() {
        super();
    }

    /**
     * Inserts a new order into the database.
     *
     * @param order The Order object to be inserted.
     */
    public void insert(Order order) {
        super.insert(order);
    }
    /**
     * Retrieves an order by its ID.
     *
     * @param id The ID of the order to be retrieved.
     * @return The Order object with the specified ID.
     */

    public Order findById(int id) {
        return super.findById(id);
    }
    /**
     * Updates an existing order in the database.
     *
     * @param order The Order object with updated information.
     */

    public void update(Order order) {
        super.update(order);
    }

    /**
     * Deletes an order from the database.
     *
     * @param id The ID of the order to be deleted.
     */
    public void delete(int id) {
        super.delete(id);
    }
}