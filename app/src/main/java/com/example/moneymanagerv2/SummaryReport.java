package com.example.moneymanagerv2;

import java.util.List;

public class SummaryReport implements ReportGenerator{
    @Override
    public void generate(List<Transactions> transactions){
        double income = 0, expenses = 0;
        for(Transactions t: transactions)
            if(t.getAmount()>0) {
                income+= t.getAmount();
            }else {
                expenses += t.getAmount();
            }
        System.out.println("Income: " + income+ " | Expenses: " + expenses);
    }
}
