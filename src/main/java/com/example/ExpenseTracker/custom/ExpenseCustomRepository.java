package com.example.ExpenseTracker.custom;

import com.example.ExpenseTracker.dto.CategoryExpenseDTO;
import com.example.ExpenseTracker.dto.ExpenseFilterRequest;
import com.example.ExpenseTracker.dto.MonthlyExpenseDTO;
import com.example.ExpenseTracker.entity.Expense;

import java.util.List;

public interface ExpenseCustomRepository {

    List<Expense> filterExpenses(String userId, ExpenseFilterRequest filterRequest);

    List<MonthlyExpenseDTO> getMonthlyExpenses(String userId);

    List<CategoryExpenseDTO> getCategoryExpenses(String userId);
}
