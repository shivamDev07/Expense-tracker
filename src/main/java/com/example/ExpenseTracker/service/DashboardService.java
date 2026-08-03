package com.example.ExpenseTracker.service;

import com.example.ExpenseTracker.dto.MonthlyExpenseDTO;
import com.example.ExpenseTracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class DashboardService {


    private final ExpenseRepository expenseRepository;
    private final MongoTemplate mongoTemplate;

    public List<MonthlyExpenseDTO> getMonthlyExpenses(String userId){

        return expenseRepository.getMonthlyExpenses(userId);

    }
}
