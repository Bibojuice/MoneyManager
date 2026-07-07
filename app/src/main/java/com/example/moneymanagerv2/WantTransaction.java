package com.example.moneymanagerv2;

import java.time.LocalDate;

public class WantTransaction extends Transactions {
    private double amount;
    private String description;
    private LocalDate date;

    public WantTransaction(double amount, String description){
        super(amount, description);
    }

    @Override
    public String getCategory(){
        return "Wants";
    }
}
