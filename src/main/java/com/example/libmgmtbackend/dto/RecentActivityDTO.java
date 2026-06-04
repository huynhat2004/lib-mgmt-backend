package com.example.libmgmtbackend.dto;

import java.util.Date;

public class RecentActivityDTO {
    private String type; // BORROW, RETURN, REGISTER
    private String bookTitle;
    private String readerName;
    private Date time;

    public RecentActivityDTO() {
    }

    public RecentActivityDTO(String type, String bookTitle, String readerName, Date time) {
        this.type = type;
        this.bookTitle = bookTitle;
        this.readerName = readerName;
        this.time = time;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getReaderName() { return readerName; }
    public void setReaderName(String readerName) { this.readerName = readerName; }

    public Date getTime() { return time; }
    public void setTime(Date time) { this.time = time; }
}
