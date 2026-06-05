package com.example.libmgmtbackend.controller;

import com.example.libmgmtbackend.dto.BaseResponse;
import com.example.libmgmtbackend.dto.EmployeeDTO;
import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<PageResponseDTO<EmployeeDTO>>> search(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(new BaseResponse<>(employeeService.searchEmployees(keyword, page, size), "success"));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<EmployeeDTO>> create(
            @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(new BaseResponse<>(employeeService.createEmployee(dto), "success"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<EmployeeDTO>> update(
            @PathVariable("id") Integer id,
            @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(new BaseResponse<>(employeeService.updateEmployee(id, dto), "success"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> delete(
            @PathVariable("id") Integer id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(new BaseResponse<>(null, "success"));
    }
}
