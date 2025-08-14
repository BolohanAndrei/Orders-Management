package DataAccess;

import Model.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

/**
 * LogDAO is a Data Access Object (DAO) class that handles database operations for the Log entity.
 * It provides methods to insert log entries into the database.
 */
public class LogDAO {
    /**
     * The Connection instance used to manage database connections.
     */
    private final Connection connection;

    /**
     * Constructor for LogDAO.
     * Initializes the DAO with the provided database connection.
     *
     * @param connection The database connection to be used by the LogDAO.
     */
    public LogDAO(Connection connection) {
        this.connection = connection;
    }

    /**
     * Inserts a new log entry into the database.
     *
     * @param log The Log object to be inserted.
     */
    public void insert(Log log) {
        String query = "INSERT INTO log (content, created_at) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, log.getContent());
            statement.setTimestamp(2, Timestamp.valueOf(log.getCreated_at()));
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}