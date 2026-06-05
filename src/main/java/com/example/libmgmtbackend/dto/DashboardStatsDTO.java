package com.example.libmgmtbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class DashboardStatsDTO {
    private long totalBooks;
    private long activeReaders;
    private long currentlyBorrowed;
    private long overdueBooks;
    private int growthPercentage;

    public DashboardStatsDTO() {
    }

    public DashboardStatsDTO(long totalBooks, long activeReaders, long currentlyBorrowed, long overdueBooks, int growthPercentage) {
        this.totalBooks = totalBooks;
        this.activeReaders = activeReaders;
        this.currentlyBorrowed = currentlyBorrowed;
        this.overdueBooks = overdueBooks;
        this.growthPercentage = growthPercentage;
    }

    public long getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(long totalBooks) {
        this.totalBooks = totalBooks;
    }

    public long getActiveReaders() {
        return activeReaders;
    }

    public void setActiveReaders(long activeReaders) {
        this.activeReaders = activeReaders;
    }

    public long getCurrentlyBorrowed() {
        return currentlyBorrowed;
    }

    public void setCurrentlyBorrowed(long currentlyBorrowed) {
        this.currentlyBorrowed = currentlyBorrowed;
    }

    public long getOverdueBooks() {
        return overdueBooks;
    }

    public void setOverdueBooks(long overdueBooks) {
        this.overdueBooks = overdueBooks;
    }

    public int getGrowthPercentage() {
        return growthPercentage;
    }

    public void setGrowthPercentage(int growthPercentage) {
        this.growthPercentage = growthPercentage;
    }
}
