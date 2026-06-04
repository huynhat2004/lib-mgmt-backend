package com.example.libmgmtbackend.controller;

import com.example.libmgmtbackend.dto.BaseResponse;
import com.example.libmgmtbackend.dto.MonthlyReportDTO;
import com.example.libmgmtbackend.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/monthly")
    public ResponseEntity<BaseResponse<List<MonthlyReportDTO>>> getMonthlyStats() {
        return ResponseEntity.ok(new BaseResponse<List<MonthlyReportDTO>>(reportService.getMonthlyStats(), "success"));
    }
}
