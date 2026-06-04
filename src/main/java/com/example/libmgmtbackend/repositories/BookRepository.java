package com.example.libmgmtbackend.repositories;

import com.example.libmgmtbackend.entity.Book;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    @Query("SELECT b FROM Book b WHERE " +
        "(:keyword IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
        "OR LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
        "OR LOWER(b.isbn) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
        "AND (:categoryId IS NULL OR b.categoryId.id = :categoryId)")
    org.springframework.data.domain.Page<Book> searchBooks(@Param("keyword") String keyword,
                                                           @Param("categoryId") Integer categoryId,
                                                           Pageable pageable);
}
