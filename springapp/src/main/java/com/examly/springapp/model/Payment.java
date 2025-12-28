package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int paymentId;

    public Payment(){   
    }
    public int getPaymentId(){
        return paymentId;
    }
    public void setPaymentId(int paymentId){
        this.paymentId=paymentId;
    }
}

