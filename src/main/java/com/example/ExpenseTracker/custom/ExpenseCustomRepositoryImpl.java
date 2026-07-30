package com.example.ExpenseTracker.custom;

import com.example.ExpenseTracker.dto.ExpenseFilterRequest;
import com.example.ExpenseTracker.entity.Expense;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ExpenseCustomRepositoryImpl implements ExpenseCustomRepository {

    private final MongoTemplate mongoTemplate;

    @Override
    public List<Expense> filterExpenses(String userId, ExpenseFilterRequest filterRequest) {

        return null;
    }
}
