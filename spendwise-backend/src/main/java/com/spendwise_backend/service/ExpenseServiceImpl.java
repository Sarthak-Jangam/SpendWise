package com.spendwise_backend.service;

import com.spendwise_backend.dto.ExpenseDto;
import com.spendwise_backend.entity.Category;
import com.spendwise_backend.entity.Expense;
import com.spendwise_backend.entity.User;
import com.spendwise_backend.exception.ExpenseNotFoundException;
import com.spendwise_backend.exception.UnauthorizedExpenseAccessException;
import com.spendwise_backend.repository.CategoryRepository;
import com.spendwise_backend.repository.ExpenseRepository;
import com.spendwise_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseServiceImpl implements  ExpenseService{

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public ExpenseDto createExpense(ExpenseDto expenseDto, String username) {
        User user= userRepository.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("User not found"));

        Category category=categoryRepository.findByName(expenseDto.getCategoryName())
                .orElseGet(()->{
                   Category newCategory=new Category();
                   newCategory.setName(expenseDto.getCategoryName());
                   return categoryRepository.save(newCategory);
                });

        Expense expense=new Expense();
        expense.setDescription(expenseDto.getDescription());
        expense.setAmount(expenseDto.getAmount());
        expense.setDate(expenseDto.getDate());
        expense.setUser(user);
        expense.setCategory(category);

        Expense savedExpense=expenseRepository.save(expense);

        return convertToDto(savedExpense);
    }

    private ExpenseDto convertToDto(Expense expense) {
        ExpenseDto dto=new ExpenseDto();
        dto.setId(expense.getId());
        dto.setDescription(expense.getDescription());
        dto.setAmount(expense.getAmount());
        dto.setDate(expense.getDate());
        dto.setCategoryName(expense.getCategory().getName());
        return dto;
    }

    @Override
    public List<ExpenseDto> getExpensesForUser(String username) {
        return expenseRepository.findByUser_Username(username).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteExpense(Long expenseId, String username) {
        Expense expense=expenseRepository.findById(expenseId)
                .orElseThrow(()->new ExpenseNotFoundException("Expense Not Found"));

        if(!expense.getUser().getUsername().equals(username)){
            throw new UnauthorizedExpenseAccessException("User does not have permission to delete this expense");
        }

        expenseRepository.delete(expense);
    }

    @Override
    public ExpenseDto updateExpense(Long expenseId, ExpenseDto expenseDto, String username) {
        Expense expense=expenseRepository.findById(expenseId)
                .orElseThrow(()->new ExpenseNotFoundException("Expense Not Found"));

        if(!expense.getUser().getUsername().equals(username)){
            throw new UnauthorizedExpenseAccessException("User does not have permission to update this expense");
        }

        Category category=categoryRepository.findByName(expenseDto.getCategoryName())
                .orElseGet(()->{
                    Category newCategory=new Category();
                    newCategory.setName(expenseDto.getCategoryName());
                    return categoryRepository.save(newCategory);
                });

        expense.setDescription(expenseDto.getDescription());
        expense.setAmount(expenseDto.getAmount());
        expense.setDate(expenseDto.getDate());
        expense.setCategory(category);

        Expense updatedExpense = expenseRepository.save(expense);
        return convertToDto(updatedExpense);
    }
}
