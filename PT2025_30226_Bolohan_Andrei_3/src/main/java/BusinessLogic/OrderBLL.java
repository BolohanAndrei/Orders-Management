package BusinessLogic;

import DataAccess.OrderDAO;
import DataAccess.ProductDAO;
import DataAccess.LogDAO;
import Model.Log;
import Model.Order;
import Model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;

/**
 * OrderBLL is a business logic layer class that handles operations related to orders.
 * It interacts with the OrderDAO and ProductDAO to manage order-related data.
 */
public class OrderBLL {
    /**
     * The OrderDAO instance used to interact with the order database.
     * The ProductDAO instance used to interact with the product database.
     * The LogDAO instance used to interact with the log database.
     * The Connection instance used to manage database connections.
     */
    private final OrderDAO orderDAO;
    private final ProductDAO productDAO;
    private final LogDAO logDAO;
    private final Connection connection;

    /**
     * Constructor for OrderBLL.
     * Initializes the OrderDAO, ProductDAO, LogDAO, and Connection instances.
     *
     * @param connection The database connection to be used by the LogDAO.
     */
    public OrderBLL(Connection connection) {
        this.orderDAO = new OrderDAO();
        this.productDAO = new ProductDAO();
        this.logDAO = new LogDAO(connection);
        this.connection = connection;
    }

    /**
     * Places an order by checking the product stock and inserting the order into the database.
     *
     * @param order The Order object to be placed.
     * @throws Exception If the order cannot be placed due to insufficient stock or invalid data.
     */
    public void placeOrder(Order order) throws Exception {
        if (order.getQuantity() <= 0) {
            throw new Exception("Quantity must be greater than zero.");
        }

        Product product = productDAO.findById(order.getProductId());
        if (product == null) {
            throw new Exception("Product not found.");
        }

        if (product.getStock() < order.getQuantity()) {
            throw new Exception("Insufficient stock.");
        }

        product.setStock(product.getStock() - order.getQuantity());
        productDAO.update(product);

        int logId = insertLogAndGetId(order);

        order.setId(logId);

        orderDAO.insert(order);
    }

    /**
     * Inserts a log entry into the database and retrieves the generated log ID.
     *
     * @param order The Order object to be logged.
     * @return The generated log ID.
     * @throws Exception If the log entry cannot be inserted.
     */
    private int insertLogAndGetId(Order order) throws Exception {
        String content = "Client ID: " + order.getClientId() + "\n" +
                "Product ID: " + order.getProductId() + "\n" +
                "Quantity: " + order.getQuantity() + "\n" +
                "Order Date: " + order.getOrderDate();

        String query = "INSERT INTO log (content, created_at) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, content);
            statement.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new Exception("Failed to retrieve log ID.");
                }
            }
        }
    }
}