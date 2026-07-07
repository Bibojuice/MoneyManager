package com.example.moneymanagerv2;

import java.util.List;

public interface ReportGenerator {
    void generate(List<Transactions> transactionsList);
}
