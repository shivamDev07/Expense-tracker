package com.example.ExpenseTracker.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Document(collection = "expenses")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Expense {

    @Id
    private String id;

    private String title;

    private String description;

    private BigDecimal amount;

    private Instant expenseDate;

    // Logged-in user's ID
    private String userId;

    // Selected category's ID
    private String categoryId;
}
