package com.dimash.expensetracker.dto;

import com.dimash.expensetracker.enums.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequest(
        @NotBlank String title,
        @NotNull @DecimalMin("0.01") BigDecimal amount,
        @NotNull LocalDate spentOn,
        @NotNull TransactionType type,
        @NotNull Long categoryId
) {
}
