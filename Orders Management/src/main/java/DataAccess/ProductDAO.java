package DataAccess;

import Model.Product;

/**
 * ProductDAO is a Data Access Object (DAO) class that provides an interface for
 * interacting with the Product table in the database. It extends the
 * AbstractDAO class, which provides common CRUD operations.
 */
public class ProductDAO extends AbstractDAO<Product> {
    /**
     * Constructor for ProductDAO.
     * Initializes the DAO with the Product class type.
     */
    public ProductDAO() {
        super();
    }
    /**
     * Inserts a new product into the database.
     *
     * @param product The Product object to be inserted.
     */

    public void insert(Product product) {
        super.insert(product);
    }
    /**
     * Updates an existing product in the database.
     *
     * @param product The Product object with updated information.
     */

    public void update(Product product) {
        super.update(product);
    }
    /**
     * Deletes a product from the database.
     *
     * @param id The ID of the product to be deleted.
     */

    public void delete(int id) {
        super.delete(id);
    }
    /**
     * Retrieves a product by its ID.
     *
     * @param id The ID of the product to be retrieved.
     * @return The Product object with the specified ID.
     */

    public Product findById(int id) {
        return super.findById(id);
    }

}
