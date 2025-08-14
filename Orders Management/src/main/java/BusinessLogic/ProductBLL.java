package BusinessLogic;

import DataAccess.ProductDAO;
import Model.Product;

import java.util.List;

/**
 * ProductBLL (Business Logic Layer) class for managing product-related operations.
 * This class acts as an intermediary between the presentation layer and the data access layer.
 */
public class ProductBLL {
    /**
     * The ProductDAO instance used to interact with the product database.
     */
    private final ProductDAO productDAO;

    /**
     * Constructor for ProductBLL.
     * Initializes the ProductDAO instance.
     */
    public ProductBLL() {
        this.productDAO = new ProductDAO();
    }

    /**
     * Adds a new product to the database.
     *
     * @param product The Product object to be added.
     */
    public void addProduct(Product product) {
        productDAO.insert(product);
    }


    /**
     * Updates an existing product in the database.
     *
     * @param product The Product object with updated information.
     */
    public void updateProduct(Product product) {
        productDAO.update(product);
    }

    /**
     * Deletes a product from the database.
     *
     * @param id The ID of the product to be deleted.
     */
    public void deleteProduct(int id) {
        productDAO.delete(id);
    }

    /**
     * Retrieves a product by its ID.
     *
     * @param id The ID of the product to be retrieved.
     * @return The Product object with the specified ID.
     */
    public Product getProductById(int id) {
        return productDAO.findById(id);
    }

    /**
     * Retrieves all products from the database.
     *
     * @return A list of all Product objects.
     */
    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }
}
