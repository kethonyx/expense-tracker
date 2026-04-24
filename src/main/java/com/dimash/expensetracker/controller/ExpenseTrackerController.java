package com.dimash.expensetracker.controller;

import com.dimash.expensetracker.dto.CategoryResponse;
import com.dimash.expensetracker.dto.SummaryResponse;
import com.dimash.expensetracker.dto.TransactionRequest;
import com.dimash.expensetracker.dto.TransactionResponse;
import com.dimash.expensetracker.enums.TransactionType;
import com.dimash.expensetracker.service.ExpenseTrackerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ExpenseTrackerController {

    private final ExpenseTrackerService expenseTrackerService;

    @GetMapping("/categories")
    public List<CategoryResponse> getCategories() {
        return expenseTrackerService.getCategories();
    }

    @GetMapping("/transactions")
    public List<TransactionResponse> getTransactions(
            @RequestParam(required = false) TransactionType type
    ) {
        return expenseTrackerService.getTransactions(type);
    }

    @PostMapping("/transactions")
    public TransactionResponse createTransaction(@Valid @RequestBody TransactionRequest request) {
        return expenseTrackerService.createTransaction(request);
    }

    @DeleteMapping("/transactions/{id}")
    public void deleteTransaction(@PathVariable Long id) {
        expenseTrackerService.deleteTransaction(id);
    }

    @GetMapping("/summary/current-month")
    public SummaryResponse getCurrentMonthSummary() {
        return expenseTrackerService.getCurrentMonthSummary();
    }
}
