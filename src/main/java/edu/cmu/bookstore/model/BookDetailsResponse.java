package edu.cmu.bookstore.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class BookDetailsResponse {

    @JsonProperty("ISBN")
    private String isbn;

    private String title;

    @JsonProperty("Author")
    private String author;

    private String description;
    private String genre;
    private BigDecimal price;
    private Integer quantity;
    private String summary;

    public BookDetailsResponse() {
    }

    public BookDetailsResponse(String isbn, String title, String author, String description,
                               String genre, BigDecimal price, Integer quantity, String summary) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.description = description;
        this.genre = genre;
        this.price = price;
        this.quantity = quantity;
        this.summary = summary;
    }

    public static BookDetailsResponse fromBook(Book book) {
        return new BookDetailsResponse(
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getDescription(),
                book.getGenre(),
                book.getPrice(),
                book.getQuantity(),
                book.getSummary()
        );
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}