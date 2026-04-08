package com.example.jpa.repository;

import com.example.jpa.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query methods from lecture
    List<Book> findByTitle(String title);
    List<Book> findByAuthorNameContaining(String author);
    List<Book> findByPublicationDateAfter(LocalDate date);
    List<Book> findByTitleAndAuthorName(String title, String author);
    List<Book> findByPageCountBetween(int min, int max);
    long countByAuthorName(String author);
    List<Book> findTop3ByOrderByPageCountDesc();

    // Query with JPQL
    @Query("SELECT b FROM Book b WHERE b.pageCount > ?1 AND b.publicationDate > ?2")
    List<Book> findLongBooksPublishedAfterDate(int pageCount, LocalDate date);

    // Named parameters
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:keyword% OR b.authorName LIKE %:keyword%")
    List<Book> searchBooks(@Param("keyword") String keyword);

    // Native SQL query
    @Query(value = "SELECT * FROM books WHERE EXTRACT(YEAR FROM publication_date) = ?1",
           nativeQuery = true)
    List<Book> findBooksPublishedInYear(int year);

    // Pagination
    Page<Book> findByAuthorName(String author, Pageable pageable);

    // Performance optimizations from lecture
    @EntityGraph(attributePaths = {"author", "categories"})
    List<Book> findAll();

    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.id = ?1")
    Optional<Book> findByIdWithAuthor(Long id);

    @Modifying
    @Query("UPDATE Book b SET b.pageCount = b.pageCount + 10 WHERE b.authorName = ?1")
    int updatePageCountForAuthor(String author);
}
