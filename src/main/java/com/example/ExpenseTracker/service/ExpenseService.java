package com.example.ExpenseTracker.service;

import com.example.ExpenseTracker.dto.DashboardSummaryDTO;
import com.example.ExpenseTracker.dto.ExpenseFilterRequest;
import com.example.ExpenseTracker.dto.MonthlyExpenseDTO;
import com.example.ExpenseTracker.entity.Expense;
import com.example.ExpenseTracker.repository.CategoryRepository;
import com.example.ExpenseTracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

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

//    summary
    public DashboardSummaryDTO getDashboardSummary(String userId) {

        List<Expense> expenses = expenseRepository.findByUserId(userId);

        BigDecimal totalExpense = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long totalTransactions = expenses.size();

        Instant startOfMonth = LocalDate.now()
                .withDayOfMonth(1)
                .atStartOfDay()
                .toInstant(ZoneOffset.UTC);

        BigDecimal thisMonthExpense = expenses.stream()
                .filter(expense -> expense.getExpenseDate() != null)
                .filter(expense -> expense.getExpenseDate().isAfter(startOfMonth))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long totalCategories = categoryRepository.countBy();

        return new DashboardSummaryDTO(
                totalExpense,
                totalTransactions,
                thisMonthExpense,
                totalCategories
        );
    }

//    dashboard service part
    public List<MonthlyExpenseDTO> getMonthlyExpenses(String userId) {

        List<MonthlyExpenseDTO> data = expenseRepository.getMonthlyExpenses(userId);

        String[] months = {
                "",
                "Jan",
                "Feb",
                "Mar",
                "Apr",
                "May",
                "Jun",
                "Jul",
                "Aug",
                "Sep",
                "Oct",
                "Nov",
                "Dec"
        };

        for (MonthlyExpenseDTO dto : data) {

            int monthNumber = Integer.parseInt(dto.getMonth());

            dto.setMonth(months[monthNumber]);
        }

        return data;
    }
}
