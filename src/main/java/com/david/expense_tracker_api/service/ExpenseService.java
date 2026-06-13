package com.david.expense_tracker_api.service;

import com.david.expense_tracker_api.dto.ExpenseRequest;
import com.david.expense_tracker_api.dto.ExpenseResponse;
import com.david.expense_tracker_api.entity.Expense;
import com.david.expense_tracker_api.exception.ExpenseNotFoundException;
import com.david.expense_tracker_api.mapper.ExpenseMapper;
import com.david.expense_tracker_api.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    @Transactional(readOnly = true)
    public ExpenseResponse findById(Long id){
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found"));

        return mapper.toResponse(expense);
    }

    @Transactional
    public ExpenseResponse updateById(Long id, ExpenseRequest request){
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found"));
        mapper.updateEntity(expense, request);
        return mapper.toResponse(expense);
    }

    @Transactional(readOnly = true)
    public List<ExpenseResponse> listExpenses(){
        List<Expense> expenses = repository.findAll();


        return mapper.toResponseList(expenses);
    }

    @Transactional
    public void deleteById(Long id){
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found"));

        repository.delete(expense);
    }


}
