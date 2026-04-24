package com.dimash.expensetracker.service;

import com.dimash.expensetracker.dto.CategoryResponse;
import com.dimash.expensetracker.dto.SummaryResponse;
import com.dimash.expensetracker.dto.TransactionRequest;
import com.dimash.expensetracker.dto.TransactionResponse;
import com.dimash.expensetracker.entity.Category;
import com.dimash.expensetracker.entity.Transaction;
import com.dimash.expensetracker.enums.TransactionType;
import com.dimash.expensetracker.repository.CategoryRepository;
import com.dimash.expensetracker.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseTrackerService {

    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> getCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toCategoryResponse)
                .toList();
    }

    public List<TransactionResponse> getTransactions(TransactionType type) {
        List<Transaction> transactions = type == null
                ? transactionRepository.findAllByOrderBySpentOnDescIdDesc()
                : transactionRepository.findAllByTypeOrderBySpentOnDescIdDesc(type);

        return transactions.stream().map(this::toTransactionResponse).toList();
    }

    public TransactionResponse createTransaction(TransactionRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Transaction transaction = Transaction.builder()
                .title(request.title())
                .amount(request.amount())
                .spentOn(request.spentOn())
                .type(request.type())
                .category(category)
                .build();

        return toTransactionResponse(transactionRepository.save(transaction));
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public SummaryResponse getCurrentMonthSummary() {
        LocalDate now = LocalDate.now();
        LocalDate fromDate = now.withDayOfMonth(1);
        LocalDate toDate = now.withDayOfMonth(now.lengthOfMonth());

        BigDecimal income = transactionRepository.sumByTypeAndDateRange(
                TransactionType.INCOME, fromDate, toDate
        );
        BigDecimal expense = transactionRepository.sumByTypeAndDateRange(
                TransactionType.EXPENSE, fromDate, toDate
        );

        return new SummaryResponse(
                income,
                expense,
                income.subtract(expense)
        );
    }

    private TransactionResponse toTransactionResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getTitle(),
                transaction.getAmount(),
                transaction.getSpentOn(),
                transaction.getType(),
                toCategoryResponse(transaction.getCategory())
        );
    }

    private CategoryResponse toCategoryResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getColor()
        );
    }
}
