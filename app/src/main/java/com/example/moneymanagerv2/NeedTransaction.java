package com.example.moneymanagerv2;
import java.time.LocalDate;

public class NeedTransaction extends Transactions {
    private double amount;
    private String description;
    private LocalDate date;


    public NeedTransaction(double amount, String description){
        super(amount, description);
    }

    @Override
    public String getCategory(){
        return "Needs";
    }
}
