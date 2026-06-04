package com.example.libmgmtbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class MonthlyReportDTO {
    private String month;
    private int borrowedBooks;
    private int returnedBooks;
    private int difference;

    public MonthlyReportDTO() {
    }

    public MonthlyReportDTO(String month, int borrowedBooks, int returnedBooks, int difference) {
        this.month = month;
        this.borrowedBooks = borrowedBooks;
        this.returnedBooks = returnedBooks;
        this.difference = difference;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(int borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public int getReturnedBooks() {
        return returnedBooks;
    }

    public void setReturnedBooks(int returnedBooks) {
        this.returnedBooks = returnedBooks;
    }

    public int getDifference() {
        return difference;
    }

    public void setDifference(int difference) {
        this.difference = difference;
    }
}
