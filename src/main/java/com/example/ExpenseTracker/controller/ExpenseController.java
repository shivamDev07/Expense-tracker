package com.example.ExpenseTracker.controller;

import com.example.ExpenseTracker.dto.ExpenseFilterRequest;
import com.example.ExpenseTracker.entity.Expense;
import com.example.ExpenseTracker.entity.User;
import com.example.ExpenseTracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody Expense expense, Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        expense.setUserId(user.getId());

        Expense savedExpense = expenseService.createExpense(expense);

        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses(Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(expenseService.getExpensesByUser(user.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable String id, Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(expenseService.getExpenseById(id, user.getId()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable String id, @RequestBody Expense expense, Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(expenseService.updateExpense(id, user.getId(), expense));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable String id, Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        expenseService.deleteExpense(id, user.getId());

        return ResponseEntity.ok("Expense deleted successfully");
    }

    @GetMapping("/search")
    public ResponseEntity<List<Expense>> searchExpenses(@RequestParam String keyword, Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(expenseService.searchExpenses(user.getId(), keyword));
    }

    @PostMapping("/filter")
    public ResponseEntity<List<Expense>> filterExpenses(@RequestBody ExpenseFilterRequest filterRequest, Authentication authentication){

        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(expenseService.filterExpenses(user.getId(), filterRequest));
    }
}
