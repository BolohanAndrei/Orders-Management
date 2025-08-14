package Model;

import java.math.BigDecimal;


public class Product {
    /**
     * Product is a class that represents a product with an ID, name, price, and stock.
     * It is used to store information about products in the system.
     *
     * @param id    The unique identifier for the product.
     * @param name  The name of the product.
     * @param price The price of the product.
     * @param stock The available stock of the product.
     */
    private int id;
    private String name;
    private BigDecimal price;
    private int stock;

    /**
     * Default constructor for creating an empty product.
     */
    public Product() {
    }

    /**
     * Constructor for creating a product with specific details.
     *
     * @param id    The unique identifier of the product.
     * @param name  The name of the product.
     * @param price The price of the product.
     * @param stock The available stock of the product.
     */
    public Product(int id, String name, BigDecimal price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    /**
     * Get the ID
     * @return
     */
    public int getId() {
        return id;
    }

    /**
     * Set id
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Get name
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * Set name
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get price
     * @return
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Set price
     * @param price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * Get stock
     * @return
     */
    public int getStock() {
        return stock;
    }

    /**
     * Set stock
     * @param stock
     */
    public void setStock(int stock) {
        this.stock = stock;
    }
}