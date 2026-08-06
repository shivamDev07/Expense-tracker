package com.example.ExpenseTracker.controller;

import com.example.ExpenseTracker.dto.CategoryExpenseDTO;
import com.example.ExpenseTracker.dto.DashboardSummaryDTO;
import com.example.ExpenseTracker.dto.MonthlyExpenseDTO;
import com.example.ExpenseTracker.dto.RecentExpenseDTO;
import com.example.ExpenseTracker.entity.User;
import com.example.ExpenseTracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DashBoardController {

    private final ExpenseService expenseService;

    @GetMapping("/summary")
    public DashboardSummaryDTO summary(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return expenseService.getDashboardSummary(user.getId());
    }

    @GetMapping("/monthly")
    public List<MonthlyExpenseDTO> monthlyExpenses(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return expenseService.getMonthlyExpenses(user.getId());
    }

    @GetMapping("/category")
    public List<CategoryExpenseDTO> categoryExpenses(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return expenseService.getCategoryExpenses(user.getId());
    }

    @GetMapping("/recent")
    public List<RecentExpenseDTO> recentExpenses(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return expenseService.getRecentExpenses(user.getId());
    }
}
