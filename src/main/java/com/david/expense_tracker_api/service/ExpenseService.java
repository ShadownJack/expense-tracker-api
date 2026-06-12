package com.david.expense_tracker_api.service;

import com.david.expense_tracker_api.dto.ExpenseRequest;
import com.david.expense_tracker_api.dto.ExpenseResponse;
import com.david.expense_tracker_api.entity.Expense;
import com.david.expense_tracker_api.mapper.ExpenseMapper;
import com.david.expense_tracker_api.repository.ExpenseRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseMapper mapper;
    private final ExpenseRepository repository;


    @Transactional
    public ExpenseResponse createExpense(ExpenseRequest request){
        Expense expense = mapper.toEntity(request);

        Expense savedExpense = repository.save(expense);


        return mapper.toResponse(savedExpense);
    }


}
