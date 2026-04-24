package com.dimash.expensetracker.dto;

import com.dimash.expensetracker.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionResponse(
        Long id,
        String title,
        BigDecimal amount,
        LocalDate spentOn,
        TransactionType type,
        CategoryResponse category
) {
}
