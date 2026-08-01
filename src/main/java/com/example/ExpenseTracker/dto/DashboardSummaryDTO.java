package com.example.ExpenseTracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryDTO {

    private BigDecimal totalExpense;
    private Long totalTransactions;
    private BigDecimal thisMonthExpense;
    private Long totalCategories;

}
