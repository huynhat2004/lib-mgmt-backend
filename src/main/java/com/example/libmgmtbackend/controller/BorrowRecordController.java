package com.example.libmgmtbackend.controller;

import com.example.libmgmtbackend.dto.BaseResponse;
import com.example.libmgmtbackend.dto.BorrowRecordDTO;
import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/borrow")
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<PageResponseDTO<BorrowRecordDTO>>> search(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(new BaseResponse<>(borrowRecordService.searchBorrows(keyword, status, page, size), "success"));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<BorrowRecordDTO>> createBorrow(@RequestBody BorrowRecordDTO dto) {
        return ResponseEntity.ok(new BaseResponse<>(borrowRecordService.createBorrow(dto), "success"));
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<BaseResponse<BorrowRecordDTO>> returnBook(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(borrowRecordService.returnBook(id), "success"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteBorrow(@PathVariable("id") Integer id) {
        borrowRecordService.deleteBorrow(id);
        return ResponseEntity.ok(new BaseResponse<>(null, "success"));
    }
}
