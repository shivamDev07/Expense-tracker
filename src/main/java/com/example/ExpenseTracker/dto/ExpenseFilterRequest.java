package com.example.ExpenseTracker.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseFilterRequest {

    private String categoryId;

    private Instant startDate;

    private Instant endDate;

    private BigDecimal minAmount;

    private BigDecimal maxAmount;
}
