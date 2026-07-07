package com.example.moneymanagerv2;

import java.time.LocalDate;

public abstract class  Transactions {
    private double amount;
    private String description; // describe whether transaction is a need or want
    private LocalDate date;

    public Transactions(double amount, String description){
        this.amount = amount;
        this.description = description;
        this.date = LocalDate.now();


    }

    //Common methods

    public double getAmount() {
        return amount;
    }

    public String getDescription(){
        return description;
    }
    public LocalDate getDate(){
        return date;
    }

    public abstract String getCategory();
}
