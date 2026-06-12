package com.david.expense_tracker_api.dto;

import java.math.BigDecimal;

public record ExpenseSummaryResponse(
        long totalExpenses,
        BigDecimal totalAmount,
        BigDecimal averageAmount,
        BigDecimal highestExpense)
{ }
