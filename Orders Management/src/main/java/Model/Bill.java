package Model;

import java.time.LocalDateTime;

/**
 * Bill is a record class that represents a bill with an ID, content, and creation date.
 * It is used to store information about bills in the system.
 *
 * @param id        The unique identifier for the bill.
 * @param content   The content of the bill.
 * @param createdAt The date and time when the bill was created.
 */
public record Bill(int id, String content, LocalDateTime createdAt) {
}