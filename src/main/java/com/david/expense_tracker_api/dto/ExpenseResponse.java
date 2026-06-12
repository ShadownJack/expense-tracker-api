package com.david.expense_tracker_api.dto;

import com.david.expense_tracker_api.entity.Category;
import com.david.expense_tracker_api.entity.PriorityLevel;

import java.math.BigDecimal;
import java.time.LocalDate;


public record ExpenseResponse(
     Long id,
     String title,
     String description,
     PriorityLevel priorityLevel,
     BigDecimal amount,
     LocalDate expenseDate,
     Category category
){
}
