package com.david.expense_tracker_api.mapper;

import com.david.expense_tracker_api.dto.ExpenseRequest;
import com.david.expense_tracker_api.dto.ExpenseResponse;
import com.david.expense_tracker_api.entity.Expense;

public class ExpenseMapper {

    public Expense toEntity(ExpenseRequest request) {
        Expense expense = new Expense();

        expense.setTitle(request.title());
        expense.setDescription(request.description());
        expense.setSubtitle(request.subtitle());
        expense.setAmount(request.amount());
        expense.setExpenseDate(request.expenseDate());
        expense.setCategory(request.category());


        return expense;
    }

    public ExpenseResponse toResponse(Expense expense) {

        return new ExpenseResponse(expense.getId(),
                expense.getTitle(),
                expense.getDescription(),
                expense.getSubtitle(),
                expense.getAmount(),
                expense.getExpenseDate(),
                expense.getCategory());
    }

}
