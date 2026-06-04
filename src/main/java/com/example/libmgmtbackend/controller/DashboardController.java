package com.example.libmgmtbackend.controller;

import com.example.libmgmtbackend.dto.BaseResponse;
import com.example.libmgmtbackend.dto.DashboardStatsDTO;
import com.example.libmgmtbackend.dto.RecentActivityDTO;
import com.example.libmgmtbackend.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/stats")
    public ResponseEntity<BaseResponse<DashboardStatsDTO>> getStats() {
        return ResponseEntity.ok(new BaseResponse<DashboardStatsDTO>(dashboardService.getStats(), "success"));
    }

    @GetMapping("/recent-activities")
    public ResponseEntity<BaseResponse<List<RecentActivityDTO>>> getRecentActivities() {
        return ResponseEntity.ok(new BaseResponse<List<RecentActivityDTO>>(dashboardService.getRecentActivities(), "success"));
    }

    @GetMapping("/top-books")
    public ResponseEntity<BaseResponse<List<Object[]>>> getTopBorrowedBooks() {
        return ResponseEntity.ok(new BaseResponse<List<Object[]>>(dashboardService.getTopBorrowedBooks(), "success"));
    }
}
