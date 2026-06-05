package com.example.libmgmtbackend.repositories;

import com.example.libmgmtbackend.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Integer> {

    long countByReaderIdIdAndStatus(Integer readerId, String status);

    long countByStatusAndDueDateBefore(String status, Date date);

    @Query("SELECT br FROM BorrowRecord br WHERE " +
           "(:keyword IS NULL OR LOWER(br.readerId.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(br.bookId.title) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:status IS NULL OR br.status = :status)")
    org.springframework.data.domain.Page<BorrowRecord> searchBorrows(
            @org.springframework.data.repository.query.Param("keyword") String keyword,
            @org.springframework.data.repository.query.Param("status") String status,
            org.springframework.data.domain.Pageable pageable);

    long countByStatus(String status);

    List<BorrowRecord> findTop10ByOrderByBorrowDateDesc();

    @Query("SELECT br.bookId, COUNT(br) as borrowCount FROM BorrowRecord br GROUP BY br.bookId ORDER BY borrowCount DESC")
    List<Object[]> findTopBorrowedBooks(org.springframework.data.domain.Pageable pageable);

    @Query(value = "SELECT MONTH(borrow_date) as m, YEAR(borrow_date) as y, COUNT(*) " +
            "FROM borrow_records WHERE borrow_date IS NOT NULL " +
            "GROUP BY YEAR(borrow_date), MONTH(borrow_date) " +
            "ORDER BY y DESC, m DESC LIMIT 4", nativeQuery = true)
    List<Object[]> getMonthlyBorrowStats();

    @Query(value = "SELECT MONTH(return_date) as m, YEAR(return_date) as y, COUNT(*) " +
            "FROM borrow_records WHERE return_date IS NOT NULL " +
            "GROUP BY YEAR(return_date), MONTH(return_date) " +
            "ORDER BY y DESC, m DESC LIMIT 4", nativeQuery = true)
    List<Object[]> getMonthlyReturnStats();
}
