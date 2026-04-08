package com.example.jpa.model;

import jakarta.persistence.*;

@Entity
public class BookDetail {
    @Id
    private Long id;

    private String publisher;
    private String language;

    @OneToOne
    @MapsId
    private Book book;

    // Constructors
    public BookDetail() {}
    public BookDetail(String publisher, String language) {
        this.publisher = publisher;
        this.language = language;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
}
