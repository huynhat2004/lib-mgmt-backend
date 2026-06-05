package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.dto.BorrowRecordDTO;
import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.entity.Book;
import com.example.libmgmtbackend.entity.BorrowRecord;
import com.example.libmgmtbackend.entity.Reader;
import com.example.libmgmtbackend.exceptions.ResourceNotFoundException;
import com.example.libmgmtbackend.repositories.BookRepository;
import com.example.libmgmtbackend.repositories.BorrowRecordRepository;
import com.example.libmgmtbackend.repositories.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowRecordService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private ReaderRepository readerRepository;

    @Autowired
    private BookRepository bookRepository;

    public PageResponseDTO<BorrowRecordDTO> searchBorrows(String keyword, String status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        // Translate status from frontend format if provided
        String dbStatus = null;
        if (status != null && !status.equalsIgnoreCase("Tất cả")) {
            if (status.equals("Đang mượn")) {
                dbStatus = "BORROWED";
            } else if (status.equals("Đã trả")) {
                dbStatus = "RETURNED";
            } else {
                dbStatus = status;
            }
        }

        Page<BorrowRecord> borrowPage = borrowRecordRepository.searchBorrows(keyword, dbStatus, pageable);
        List<BorrowRecordDTO> content = borrowPage.getContent().stream().map(this::convertToDTO).collect(Collectors.toList());

        PageResponseDTO<BorrowRecordDTO> response = new PageResponseDTO<>();
        response.setContent(content);
        response.setPageNo(borrowPage.getNumber());
        response.setPageSize(borrowPage.getSize());
        response.setTotalElements(borrowPage.getTotalElements());
        response.setTotalPages(borrowPage.getTotalPages());
        response.setLast(borrowPage.isLast());
        return response;
    }

    @Transactional
    public BorrowRecordDTO createBorrow(BorrowRecordDTO dto) {
        Reader reader = readerRepository.findById(dto.getReaderId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy độc giả"));

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách"));

        if (book.getCurrentQuantity() <= 0) {
            throw new RuntimeException("Sách này hiện đã hết trong kho");
        }

        // Decrement book stock
        book.setCurrentQuantity(book.getCurrentQuantity() - 1);
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setReaderId(reader);
        record.setBookId(book);
        record.setBorrowDate(dto.getBorrowDate() != null ? dto.getBorrowDate() : new Date());
        record.setDueDate(dto.getDueDate());
        record.setStatus("BORROWED");

        record = borrowRecordRepository.save(record);
        return convertToDTO(record);
    }

    @Transactional
    public BorrowRecordDTO returnBook(Integer id) {
        BorrowRecord record = borrowRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu mượn"));
        if ("RETURNED".equals(record.getStatus())) {
            throw new RuntimeException("Sách trong phiếu mượn này đã được trả trước đó");
        }
        // Update status and return date
        record.setStatus("RETURNED");
        record.setReturnDate(new Date());
        // Increment book stock
        Book book = record.getBookId();
        if (book != null) {
            book.setCurrentQuantity(book.getCurrentQuantity() + 1);
            bookRepository.save(book);
        }
        record = borrowRecordRepository.save(record);
        return convertToDTO(record);
    }

    @Transactional
    public void deleteBorrow(Integer id) {
        BorrowRecord record = borrowRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu mượn"));
        // If the book is still borrowed, we return it to stock when deleting the record
        if ("BORROWED".equals(record.getStatus())) {
            Book book = record.getBookId();
            if (book != null) {
                book.setCurrentQuantity(book.getCurrentQuantity() + 1);
                bookRepository.save(book);
            }
        }
        borrowRecordRepository.deleteById(id);
    }

    private BorrowRecordDTO convertToDTO(BorrowRecord record) {
        BorrowRecordDTO dto = new BorrowRecordDTO();
        dto.setId(record.getId());
        if (record.getReaderId() != null) {
            dto.setReaderId(record.getReaderId().getId());
            dto.setReaderName(record.getReaderId().getFullName());
        }
        if (record.getBookId() != null) {
            dto.setBookId(record.getBookId().getId());
            dto.setBookTitle(record.getBookId().getTitle());
        }
        dto.setBorrowDate(record.getBorrowDate());
        dto.setDueDate(record.getDueDate());
        dto.setReturnDate(record.getReturnDate());
        // Translate status for frontend
        if ("BORROWED".equals(record.getStatus())) {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.set(java.util.Calendar.HOUR_OF_DAY, 0);
            cal.set(java.util.Calendar.MINUTE, 0);
            cal.set(java.util.Calendar.SECOND, 0);
            cal.set(java.util.Calendar.MILLISECOND, 0);
            java.util.Date startOfToday = cal.getTime();

            if (record.getDueDate() != null && record.getDueDate().before(startOfToday)) {
                dto.setStatus("Quá hạn");
            } else {
                dto.setStatus("Đang mượn");
            }
        } else if ("RETURNED".equals(record.getStatus())) {
            dto.setStatus("Đã trả");
        } else {
            dto.setStatus(record.getStatus());
        }
        return dto;
    }
}
