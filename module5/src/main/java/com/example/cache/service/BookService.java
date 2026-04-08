package com.example.cache.service;

import com.example.cache.model.Book;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Cacheable(value = "books", key = "#id")
    public Book findBookById(Long id) {
        // Simulate expensive database call
        simulateSlowService();
        return new Book(id, "Sample Book", "Sample Author");
    }

    @CachePut(value = "books", key = "#book.id")
    public Book updateBook(Book book) {
        return book;
    }

    @CacheEvict(value = "books", key = "#id")
    public void deleteBook(Long id) {
        // Delete logic
    }

    @CacheEvict(value = "books", allEntries = true)
    public void clearCache() {
        // Clear all entries
    }

    private void simulateSlowService() {
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
