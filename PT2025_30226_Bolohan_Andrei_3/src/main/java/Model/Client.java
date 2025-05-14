package Model;

/**
 * Represents a client in the system.
 */
public class Client {
    private int id;
    private String name;
    private String email;
    private String phone;

    /**
     * Default constructor for creating an empty client.
     */
    public Client() {
    }

    /**
     * Constructor for creating a client with specific details.
     *
     * @param id    the unique identifier of the client
     * @param name  the name of the client
     * @param email the email address of the client
     * @param phone the phone number of the client
     */
    public Client(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    /**
     * Gets the unique identifier of the client.
     *
     * @return the client ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the client.
     *
     * @param id the client ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the name of the client.
     *
     * @return the client's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the client.
     *
     * @param name the client's name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the email address of the client.
     *
     * @return the client's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address of the client.
     *
     * @param email the client's email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the phone number of the client.
     *
     * @return the client's phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the phone number of the client.
     *
     * @param phone the client's phone number to set
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
}