package com.spendwise_backend.controller;

import com.spendwise_backend.dto.ExpenseDto;
import com.spendwise_backend.service.ExpenseService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseDto> createExpense(@RequestBody ExpenseDto expenseDto, Authentication authentication){
            String username=authentication.getName();
            ExpenseDto savedExpense=expenseService.createExpense(expenseDto,username);
            return new ResponseEntity<>(savedExpense, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseDto>> getExpenses(Authentication authentication){
        String username=authentication.getName();
        List<ExpenseDto> expenses=expenseService.getExpensesForUser(username);
        return new ResponseEntity<>(expenses,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseDto> updateExpense(@PathVariable Long id,@RequestBody ExpenseDto expenseDto,Authentication authentication){
        String username= authentication.getName();
        ExpenseDto updatedExpense=expenseService.updateExpense(id,expenseDto,username);
        return new ResponseEntity<>(updatedExpense,HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id,Authentication authentication){
        String username=authentication.getName();
        expenseService.deleteExpense(id,username);
        return new ResponseEntity<>("Expense Deleted Successfully",HttpStatus.OK);
    }
}
