package com.example.libmgmtbackend.repositories;

import com.example.libmgmtbackend.entity.Reader;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReaderRepository extends JpaRepository<Reader, Integer> {

    @Query("SELECT r FROM Reader r WHERE " +
            "(:keyword IS NULL OR LOWER(r.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(r.email) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(r.code) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Reader> searchReaders(@Param("keyword") String keyword, Pageable pageable);

    long countByStatus(String status);

    List<Reader> findTop5ByOrderByCreatedAtDesc();
}
