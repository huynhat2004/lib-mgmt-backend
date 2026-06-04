package com.example.libmgmtbackend.dto;

import java.util.Date;

public class ReaderDTO {
    private Integer id;
    private String code;
    private String fullName;
    private String email;
    private String phone;
    private String status;
    private Date createdAt;
    private Integer currentlyBorrowingCount;

    public ReaderDTO() {
    }

    public ReaderDTO(Integer id, String code, String fullName, String email, String phone,
                     String status, Date createdAt, Integer currentlyBorrowingCount) {
        this.id = id;
        this.code = code;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.createdAt = createdAt;
        this.currentlyBorrowingCount = currentlyBorrowingCount;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Integer getCurrentlyBorrowingCount() { return currentlyBorrowingCount; }
    public void setCurrentlyBorrowingCount(Integer currentlyBorrowingCount) {
        this.currentlyBorrowingCount = currentlyBorrowingCount;
    }
}
