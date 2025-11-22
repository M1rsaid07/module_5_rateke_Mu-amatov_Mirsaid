package sv.Entity;

public class Book {
    private Integer id;
    private String title;
    private Integer publishYear;
    private Double price;
    private Author author;

    public Book() {}

    public Book(String title, Integer publishYear, Double price, Integer authorId) {
        this.title = title;
        this.publishYear = publishYear;
        this.price = price;
        this.author = new Author();
        this.author.setId(authorId);
    }

    // GETTER & SETTER

    @Override
    public String toString() {
        return id + " | " + title + " | " + publishYear + " | " + price + " | Author: " + author;
    }
}
