package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.dto.DashboardStatsDTO;
import com.example.libmgmtbackend.dto.RecentActivityDTO;
import com.example.libmgmtbackend.entity.Book;
import com.example.libmgmtbackend.entity.BorrowRecord;
import com.example.libmgmtbackend.entity.Reader;
import com.example.libmgmtbackend.repositories.BookRepository;
import com.example.libmgmtbackend.repositories.BorrowRecordRepository;
import com.example.libmgmtbackend.repositories.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ReaderRepository readerRepository;

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    public DashboardStatsDTO getStats() {
        long totalBooks = bookRepository.count();
        long activeReaders = readerRepository.countByStatus("ACTIVE");
        long currentlyBorrowed = borrowRecordRepository.countByStatus("BORROWED");
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.set(java.util.Calendar.HOUR_OF_DAY, 0);
        cal.set(java.util.Calendar.MINUTE, 0);
        cal.set(java.util.Calendar.SECOND, 0);
        cal.set(java.util.Calendar.MILLISECOND, 0);
        java.util.Date startOfToday = cal.getTime();
        long overdueBooks = borrowRecordRepository.countByStatusAndDueDateBefore("BORROWED", startOfToday);
        return new DashboardStatsDTO(totalBooks, activeReaders, currentlyBorrowed, overdueBooks, 12);
    }

    public List<RecentActivityDTO> getRecentActivities() {
        List<RecentActivityDTO> activities = new ArrayList<>();
        List<BorrowRecord> borrows = borrowRecordRepository.findTop10ByOrderByBorrowDateDesc();
        for (BorrowRecord br : borrows) {
            if (br.getBorrowDate() != null) {
                activities.add(new RecentActivityDTO(
                        "BORROW",
                        br.getBookId() != null ? br.getBookId().getTitle() : "N/A",
                        br.getReaderId() != null ? br.getReaderId().getFullName() : "N/A",
                        br.getBorrowDate()
                ));
            }
            if (br.getReturnDate() != null) {
                activities.add(new RecentActivityDTO(
                        "RETURN",
                        br.getBookId() != null ? br.getBookId().getTitle() : "N/A",
                        br.getReaderId() != null ? br.getReaderId().getFullName() : "N/A",
                        br.getReturnDate()
                ));
            }
        }

        List<Reader> recentReaders = readerRepository.findTop5ByOrderByCreatedAtDesc();
        for (Reader r : recentReaders) {
            if (r.getCreatedAt() != null) {
                activities.add(new RecentActivityDTO(
                        "REGISTER",
                        "N/A",
                        r.getFullName(),
                        r.getCreatedAt()
                ));
            }
        }
        return activities.stream()
                .sorted(Comparator.comparing(RecentActivityDTO::getTime).reversed())
                .limit(10)
                .collect(Collectors.toList());
    }

    public List<Object[]> getTopBorrowedBooks() {
        return borrowRecordRepository.findTopBorrowedBooks(PageRequest.of(0, 5));
    }
}
