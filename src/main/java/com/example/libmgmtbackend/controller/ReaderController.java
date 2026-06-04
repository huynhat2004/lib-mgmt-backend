package com.example.libmgmtbackend.controller;

import com.example.libmgmtbackend.dto.BaseResponse;
import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.dto.ReaderDTO;
import com.example.libmgmtbackend.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reader")
public class ReaderController {

    @Autowired
    private ReaderService readerService;

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<PageResponseDTO<ReaderDTO>>> search(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(new BaseResponse<PageResponseDTO<ReaderDTO>>(readerService.searchReaders(keyword, page, size), "success"));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ReaderDTO>> createReader(@RequestBody ReaderDTO readerDTO) {
        return ResponseEntity.ok(new BaseResponse<ReaderDTO>(readerService.createReader(readerDTO), "success"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<ReaderDTO>> updateReader(@PathVariable("id") Integer id, @RequestBody ReaderDTO readerDTO) {
        return ResponseEntity.ok(new BaseResponse<ReaderDTO>(readerService.updateReader(id, readerDTO), "success"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteReader(@PathVariable("id") Integer id) {
        readerService.deleteReader(id);
        return ResponseEntity.ok(new BaseResponse<Void>(null, "success"));
    }
}
