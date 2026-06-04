package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.dto.MonthlyReportDTO;
import com.example.libmgmtbackend.repositories.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    public List<MonthlyReportDTO> getMonthlyStats() {
        List<Object[]> borrows = borrowRecordRepository.getMonthlyBorrowStats();
        List<Object[]> returns = borrowRecordRepository.getMonthlyReturnStats();
        List<MonthlyReportDTO> report = new ArrayList<>();
        for (int i = 0; i < borrows.size(); i++) {
            Object[] borrowStat = borrows.get(i);
            int month = (int) borrowStat[0];
            int year = (int) borrowStat[1];
            long borrowCount = (long) borrowStat[2];
            long returnCount = 0;
            for (Object[] returnStat : returns) {
                if ((int) returnStat[0] == month && (int) returnStat[1] == year) {
                    returnCount = (long) returnStat[2];
                    break;
                }
            }
            MonthlyReportDTO dto = new MonthlyReportDTO();
            dto.setMonth("Tháng " + month);
            dto.setBorrowedBooks((int) borrowCount);
            dto.setReturnedBooks((int) returnCount);
            dto.setDifference((int) (borrowCount - returnCount));
            report.add(dto);
        }
        return report;
    }
}
