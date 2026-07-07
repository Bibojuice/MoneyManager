package com.example.moneymanagerv2;

import java.util.*;

public class MoneyManager {
    ArrayList<Transactions> transactions = new ArrayList<>();

    public void addTransaction(Transactions t){
        transactions.add(t);
    }

    public void runReport(ReportGenerator report){
        report.generate(transactions);
    }

    public static void main(String[] args) {
        MoneyManager manager = new MoneyManager();

        manager.addTransaction(new NeedTransaction(1000, "Salary"));
        manager.addTransaction(new NeedTransaction(-500, "Groceries"));
        manager.addTransaction(new WantTransaction(-200, "Netflix"));

        manager.runReport(new SummaryReport());
        manager.runReport(new CategoryReport());


    }
}