package com.example.ExpenseTracker.controller;

import com.example.ExpenseTracker.dto.DashboardSummaryDTO;
import com.example.ExpenseTracker.dto.MonthlyExpenseDTO;
import com.example.ExpenseTracker.service.DashboardService;
import com.example.ExpenseTracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DashBoardController {

    private final ExpenseService expenseService;
    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary(@RequestParam String userId) {

        return expenseService.getDashboardSummary(userId);

    }

    @GetMapping("/monthly")
    public ResponseEntity<List<MonthlyExpenseDTO>> getMonthlyExpenses(
            @RequestParam String userId) {

        return ResponseEntity.ok(
                dashboardService.getMonthlyExpenses(userId)
        );
    }
}
