package com.comp_307.bookstore.repository;

import com.comp_307.bookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // ========================
    // FIND BY UNIQUE FIELDS
    // ========================
    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    // ========================
    // SEARCH BY TEXT
    // ========================
    List<Book> findByAuthorContainingIgnoreCase(String author);

    List<Book> findByTitleContainingIgnoreCase(String title);

    // ========================
    // SEARCH BY PRICE RANGE
    // ========================
    @Query("""
           SELECT b
           FROM Book b
           WHERE b.price BETWEEN :minPrice AND :maxPrice
           """)
    List<Book> findByPriceRange(
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice
    );
}