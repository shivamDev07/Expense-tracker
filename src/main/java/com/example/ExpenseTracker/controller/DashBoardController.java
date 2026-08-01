package com.example.ExpenseTracker.controller;

import com.example.ExpenseTracker.dto.DashboardSummaryDTO;
import com.example.ExpenseTracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DashBoardController {

    private final ExpenseService expenseService;

    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary(@RequestParam String userId) {

        return expenseService.getDashboardSummary(userId);

    }
}
