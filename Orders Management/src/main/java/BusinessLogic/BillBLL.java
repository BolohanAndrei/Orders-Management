package BusinessLogic;

import DataAccess.LogDAO;
import Model.Bill;
import Model.Log;

import java.sql.Connection;
import java.time.LocalDateTime;

/**
 * BillBLL is a business logic layer class that handles operations related to bills.
 * It interacts with the LogDAO to insert bill information into the log.
 */

public class BillBLL {
    /**
     * The LogDAO instance used to interact with the log database.
     */
    private final LogDAO logDAO;

    /**
     * Constructor for BillBLL.
     *
     * @param connection The database connection to be used by the LogDAO.
     */
    public BillBLL(Connection connection) {
        this.logDAO = new LogDAO(connection);
    }

    /**
     * Inserts a bill into the log.
     *
     * @param bill The Bill object to be inserted into the log.
     */
    public void insertBillIntoLog(Bill bill) {
        Log log = new Log(0, bill.content(), LocalDateTime.now());
        logDAO.insert(log);
    }
}