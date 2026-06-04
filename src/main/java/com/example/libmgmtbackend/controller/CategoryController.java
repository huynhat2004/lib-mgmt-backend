package com.example.libmgmtbackend.controller;

import com.example.libmgmtbackend.dto.BaseResponse;
import com.example.libmgmtbackend.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.libmgmtbackend.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @GetMapping("/all")
    public ResponseEntity<BaseResponse<List<Category>>> findAll() {
        return ResponseEntity.ok(new BaseResponse<List<Category>>(categoryService.findAll(), "success"));
    }
}
