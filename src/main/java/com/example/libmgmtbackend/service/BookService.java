package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.dto.BookDTO;
import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.entity.Book;
import com.example.libmgmtbackend.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.libmgmtbackend.repositories.BookRepository;
import com.example.libmgmtbackend.repositories.CategoryRepository;

import com.example.libmgmtbackend.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public PageResponseDTO<BookDTO> searchBooks(String keyword, Integer categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Book> bookPage = bookRepository.searchBooks(keyword, categoryId, pageable);
        List<BookDTO> content = bookPage.getContent().stream().map(book -> {
            BookDTO dto = new BookDTO();
            dto.setId(book.getId());
            dto.setTitle(book.getTitle());
            dto.setAuthor(book.getAuthor());
            dto.setIsbn(book.getIsbn());
            dto.setCategoryId(book.getCategoryId() != null ? book.getCategoryId().getId() : null);
            dto.setCategoryName(book.getCategoryId() != null ? book.getCategoryId().getName() : null);
            dto.setTotalQuantity(book.getTotalQuantity());
            dto.setCurrentQuantity(book.getCurrentQuantity());
            return dto;
        }).collect(Collectors.toList());
        PageResponseDTO<BookDTO> response = new PageResponseDTO<>();
        response.setContent(content);
        response.setPageNo(bookPage.getNumber());
        response.setPageSize(bookPage.getSize());
        response.setTotalElements(bookPage.getTotalElements());
        response.setTotalPages(bookPage.getTotalPages());
        response.setLast(bookPage.isLast());
        return response;
    }

    public BookDTO createBook(BookDTO bookDTO) {
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setTotalQuantity(bookDTO.getTotalQuantity());
        book.setCurrentQuantity(bookDTO.getTotalQuantity()); // Ban đầu current = total
        if (bookDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(bookDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            book.setCategoryId(category);
        }
        book = bookRepository.save(book);
        bookDTO.setId(book.getId());
        bookDTO.setCurrentQuantity(book.getCurrentQuantity());
        return bookDTO;
    }

    public BookDTO updateBook(Integer id, BookDTO bookDTO) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        int diff = bookDTO.getTotalQuantity() - book.getTotalQuantity();
        book.setTotalQuantity(bookDTO.getTotalQuantity());
        book.setCurrentQuantity(book.getCurrentQuantity() + diff);
        if (bookDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(bookDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            book.setCategoryId(category);
        }
        book = bookRepository.save(book);
        return bookDTO;
    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }
}
