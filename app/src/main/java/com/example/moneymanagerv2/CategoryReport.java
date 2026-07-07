package com.example.moneymanagerv2;

import java.util.List;

public class CategoryReport implements ReportGenerator{
    @Override
    public void generate(List<Transactions> transactions){
        double needTotal = 0, wantTotal = 0;
        for(Transactions t : transactions){
            if(t.getCategory().equals("Needs")){
                needTotal += t.getAmount();
            } else {
                wantTotal += t.getAmount();
            }
            System.out.println("Needs: " + needTotal + " | Wants: " + wantTotal);
        }
    }
}
