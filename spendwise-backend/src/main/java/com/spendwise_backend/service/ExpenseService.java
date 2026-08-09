package com.spendwise_backend.service;

import com.spendwise_backend.dto.ExpenseDto;

import java.util.List;

public interface ExpenseService {
    ExpenseDto createExpense(ExpenseDto expenseDto,String username);
    List<ExpenseDto> getExpensesForUser(String username);
    void deleteExpense(Long expenseId,String username);
    ExpenseDto updateExpense(Long expenseId,ExpenseDto expenseDto,String username);
}
