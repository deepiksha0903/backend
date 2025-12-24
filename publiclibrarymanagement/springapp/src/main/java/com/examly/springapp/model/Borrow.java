package com.examly.springapp.model;

import java.util.Date;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity

public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long borrowId;
    
    @ManyToOne
    private Book book;
    
    @ManyToOne
    private Member member;
    @Temporal(TemporalType.DATE)
    private Date borrowDate;
    @Temporal(TemporalType.DATE)
    private Date returnDate;

    public Borrow(){

    }
    public long getId(){
        return borrowId;
    }
    public void setId(long borrowId){
        this.borrowId=borrowId;
    }
    public Book getBook(){
        return book;
    }
    public void setBook(Book book){
        this.book=book;
    }
    public Member getMember(){
        return member;
    }
    public void setMember(Member member){
        this.member=member;
    }
    public Date getBorrowDate(){
        return borrowDate;
    }
    public void setBorrowDate(Date borrowDate){
        this.borrowDate=borrowDate;
    }
    public Date getReturnDate(){
        return returnDate;
    }
    public void setReturnDate(Date returnDate){
        this.returnDate=returnDate;
    }
}
