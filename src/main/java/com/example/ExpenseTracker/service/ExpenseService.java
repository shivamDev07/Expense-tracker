package com.example.ExpenseTracker.service;

import com.example.ExpenseTracker.dto.*;
import com.example.ExpenseTracker.entity.Category;
import com.example.ExpenseTracker.entity.Expense;
import com.example.ExpenseTracker.repository.CategoryRepository;
import com.example.ExpenseTracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.*;
import java.util.*;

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

        List<Expense> expenses = expenseRepository.findByUserId(userId);

        Map<String, BigDecimal> monthlyData = new LinkedHashMap<>();

        for (Month month : Month.values()) {
            monthlyData.put(month.name().substring(0, 3), BigDecimal.ZERO);
        }

        for (Expense expense : expenses) {

            if (expense.getExpenseDate() == null) {
                continue;
            }

            String month = expense.getExpenseDate()
                    .atZone(ZoneId.systemDefault())
                    .getMonth()
                    .name()
                    .substring(0, 3);

            monthlyData.put(
                    month,
                    monthlyData.get(month).add(expense.getAmount())
            );
        }

        List<MonthlyExpenseDTO> response = new ArrayList<>();

        monthlyData.forEach((month, amount) ->
                response.add(
                        new MonthlyExpenseDTO(
                                month,
                                amount.doubleValue()
                        )
                )
        );

        return response;
    }

    public List<CategoryExpenseDTO> getCategoryExpenses(String userId) {

        List<Expense> expenses = expenseRepository.findByUserId(userId);
        List<Category> categories = categoryRepository.findAll();

        Map<String, BigDecimal> categoryMap = new HashMap<>();

        for (Category category : categories) {
            categoryMap.put(category.getId(), BigDecimal.ZERO);
        }

        for (Expense expense : expenses) {

            if (expense.getCategoryId() == null) {
                continue;
            }

            BigDecimal amount = categoryMap.getOrDefault(
                    expense.getCategoryId(),
                    BigDecimal.ZERO
            );

            categoryMap.put(
                    expense.getCategoryId(),
                    amount.add(expense.getAmount())
            );
        }

        List<CategoryExpenseDTO> response = new ArrayList<>();

        for (Category category : categories) {

            response.add(
                    new CategoryExpenseDTO(
                            category.getName(),
                            categoryMap.getOrDefault(
                                    category.getId(),
                                    BigDecimal.ZERO
                            )
                    )
            );

        }

        return response;

    }

    public List<RecentExpenseDTO> getRecentExpenses(String userId) {

        return expenseRepository.findByUserId(userId)
                .stream()
                .sorted(
                        Comparator.comparing(Expense::getExpenseDate).reversed()
                )
                .limit(5)
                .map(expense -> new RecentExpenseDTO(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getExpenseDate(),
                        expense.getCategoryId()
                ))
                .toList();

    }
}
