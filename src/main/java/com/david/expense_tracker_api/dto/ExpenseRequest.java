package com.david.expense_tracker_api.dto;

import com.david.expense_tracker_api.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseRequest(
        @NotBlank
        String title,
        String description,
        String subtitle,
        @NotNull
        @Positive
        BigDecimal amount,
        @NotNull
        LocalDate expenseDate,
        @NotNull
        Category category
) {
}
