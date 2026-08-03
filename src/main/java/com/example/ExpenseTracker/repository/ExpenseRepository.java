package com.example.ExpenseTracker.repository;

import com.example.ExpenseTracker.custom.ExpenseCustomRepository;
import com.example.ExpenseTracker.dto.MonthlyExpenseDTO;
import com.example.ExpenseTracker.entity.Expense;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends MongoRepository<Expense,String>, ExpenseCustomRepository {

    List<Expense> findByUserId(String userId);

    List<Expense> findByCategoryId(String categoryId);

    List<Expense> findByUserIdAndCategoryId(String userId, String categoryId);

    List<Expense> findByUserIdAndExpenseDateBetween(String userId, Instant startDate, Instant endDate);

    List<Expense> findByUserIdAndTitleContainingIgnoreCase(String userId, String keyword);

    Optional<Expense> findByIdAndUserId(String id, String userId);

    Page<Expense> findByUserId(String userId, Pageable pageable);
}
