package com.example.ExpenseTracker.service;

import com.example.ExpenseTracker.dto.ExpenseFilterRequest;
import com.example.ExpenseTracker.entity.Expense;
import com.example.ExpenseTracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    // Create Expense
    public Expense createExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // Get All Expenses of Logged-in User
    public List<Expense> getExpensesByUser(String userId) {
        return expenseRepository.findByUserId(userId);
    }

    // Get Expense by ID
    public Expense getExpenseById(String expenseId, String userId) {

        return expenseRepository
                .findByIdAndUserId(expenseId, userId)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
    }

    // Update Expense
    public Expense updateExpense(String expenseId,
                                 String userId,
                                 Expense updatedExpense) {

        Expense expense = getExpenseById(expenseId, userId);

        expense.setTitle(updatedExpense.getTitle());
        expense.setDescription(updatedExpense.getDescription());
        expense.setAmount(updatedExpense.getAmount());
        expense.setExpenseDate(updatedExpense.getExpenseDate());
        expense.setCategoryId(updatedExpense.getCategoryId());

        return expenseRepository.save(expense);
    }

    // Delete Expense
    public void deleteExpense(String expenseId,
                              String userId) {

        Expense expense = getExpenseById(expenseId, userId);

        expenseRepository.delete(expense);
    }

//    Search Expense
    public List<Expense> searchExpenses(String userId, String keyword) {

        return expenseRepository.findByUserIdAndTitleContainingIgnoreCase(userId, keyword);
    }

    public List<Expense> filterExpenses(String userId, ExpenseFilterRequest filterRequest){

        return expenseRepository.filterExpenses(userId, filterRequest);
    }

    public Page<Expense> getExpensesByUser(String userId, Pageable pageable) {
        return expenseRepository.findByUserId(userId, pageable);
    }
}
