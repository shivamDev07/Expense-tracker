package com.example.ExpenseTracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecentExpenseDTO {

    private String id;
    private String title;
    private BigDecimal amount;
    private Instant expenseDate;
    private String categoryId;
}
