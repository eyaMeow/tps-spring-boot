package com.example.test.repository;

import com.example.test.model.Book;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    @DisplayName("Should find book by ISBN")
    void shouldFindBookByISBN() {
        // Arrange
        String isbn = "1234567890";
        Book book = new Book(null, "Test Book", "Test Author", isbn);
        bookRepository.save(book);

        // Act
        Optional<Book> foundBook = bookRepository.findByIsbn(isbn);

        // Assert
        assertTrue(foundBook.isPresent());
        assertEquals(isbn, foundBook.get().getIsbn());
    }
}
