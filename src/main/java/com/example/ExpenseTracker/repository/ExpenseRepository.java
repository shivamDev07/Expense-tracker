package com.example.ExpenseTracker.repository;

import com.example.ExpenseTracker.entity.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface ExpenseRepository extends MongoRepository<Expense,String> {

    List<Expense> findByUserId(String userId);

    List<Expense> findByCategoryId(String categoryId);

    List<Expense> findByUserIdAndCategoryId(String userId, String categoryId);

    List<Expense> findByUserIdAndExpenseDateBetween(String userId, Instant startDate, Instant endDate);

    List<Expense> findByUserIdAndTitleContainingIgnoreCase(String userId, String keyword);
}
