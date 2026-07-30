package com.example.ExpenseTracker.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class ExpenseTracker {

    private String categoryId;

    private Instant startDate;

    private Instant endDate;

    private BigDecimal minAmount;

    private BigDecimal maxAmount;
}
