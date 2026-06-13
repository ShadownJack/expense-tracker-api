package com.david.expense_tracker_api.controller;

import com.david.expense_tracker_api.dto.ExpenseRequest;
import com.david.expense_tracker_api.dto.ExpenseResponse;
import com.david.expense_tracker_api.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService service;

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(@Valid @RequestBody ExpenseRequest request) {
        ExpenseResponse response = service.createExpense(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping( "/{id}")
    public ResponseEntity<ExpenseResponse> findId(@PathVariable Long id){
        ExpenseResponse response = service.findById(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateById(@PathVariable Long id, @Valid @RequestBody ExpenseRequest request){
        ExpenseResponse response = service.updateById(id, request);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> listExpenses(){
        List<ExpenseResponse> response = service.listExpenses();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<ExpenseResponse> deleteById(@PathVariable Long id){

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }


}
