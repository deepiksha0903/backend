package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;


@Entity

public class Fine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long fineId;
  
    private double amount;
    @OneToOne
    private Borrow borrow;

    public Fine(){

    }
    public long getId(){
        return fineId;
    }
    public void setId(long fineId){
        this.fineId=fineId;
    }
    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }
    public Borrow getBorrow(){
        return borrow;
    }
    public void setBorrow(Borrow borrow){
        this.borrow=borrow;
    }
}
