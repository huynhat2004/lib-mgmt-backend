package com.example.libmgmtbackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "BORROW_RECORDS")
public class BorrowRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name = "READER_ID", referencedColumnName = "ID")
    @ManyToOne
    private Reader readerId;

    @JoinColumn(name = "BOOK_ID", referencedColumnName = "ID")
    @ManyToOne
    private Book bookId;

    @Column(name = "BORROW_DATE")
    private Date borrowDate;

    @Column(name = "DUE_DATE")
    private Date dueDate;

    @Column(name = "RETURN_DATE")
    private Date returnDate;

    @Column(name = "STATUS")
    private String status;

    public BorrowRecord() {
    }

    public BorrowRecord(Integer id, Reader readerId, Book bookId, Date borrowDate, Date dueDate, Date returnDate, String status) {
        this.id = id;
        this.readerId = readerId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Reader getReaderId() { return readerId; }
    public void setReaderId(Reader readerId) { this.readerId = readerId; }

    public Book getBookId() { return bookId; }
    public void setBookId(Book bookId) { this.bookId = bookId; }

    public Date getBorrowDate() { return borrowDate; }
    public void setBorrowDate(Date borrowDate) { this.borrowDate = borrowDate; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
