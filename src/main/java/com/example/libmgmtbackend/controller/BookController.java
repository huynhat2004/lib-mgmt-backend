package com.example.libmgmtbackend.controller;

import com.example.libmgmtbackend.dto.BaseResponse;
import com.example.libmgmtbackend.dto.BookDTO;
import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<PageResponseDTO<BookDTO>>> search(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "categoryId", required = false) Integer categoryId,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(new BaseResponse<PageResponseDTO<BookDTO>>(bookService.searchBooks(keyword, categoryId, page, size), "success"));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<BookDTO>> createBook(@RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(new BaseResponse<BookDTO>(bookService.createBook(bookDTO), "success"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<BookDTO>> updateBook(@PathVariable("id") Integer id, @RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(new BaseResponse<BookDTO>(bookService.updateBook(id, bookDTO), "success"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteBook(@PathVariable("id") Integer id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(new BaseResponse<Void>(null, "success"));
    }
}
