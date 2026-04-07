package models;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;
    private int categoryId;

    public Book() {
    }

    // Constructor without ID (for inserting new books)
    public Book(String title, String author, double price, int categoryId) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.categoryId = categoryId;
    }

    // Constructor with ID (for retrieving from DB)
    public Book(int id, String title, String author, double price, int categoryId) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.categoryId = categoryId;
    }

    // --- Getters and Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
}