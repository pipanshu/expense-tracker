package com.pipanshu.expensetracker.service;

import com.pipanshu.expensetracker.dto.ExpenseRequest;
import com.pipanshu.expensetracker.dto.ExpenseResponse;
import com.pipanshu.expensetracker.model.Expense;
import com.pipanshu.expensetracker.model.User;
import com.pipanshu.expensetracker.repository.ExpenseRepository;
import com.pipanshu.expensetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseResponse createExpense(ExpenseRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Expense expense = new Expense();
        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getDate());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());
        expense.setUser(user);

        return toResponse(expenseRepository.save(expense));
    }

    public List<ExpenseResponse> getAllExpenses(Long userId) {
        return expenseRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ExpenseResponse getExpenseById(Long id) {
        return toResponse(expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with id: " + id)));
    }

    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {
        Expense existing = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with id: " + id));
        existing.setTitle(request.getTitle());
        existing.setAmount(request.getAmount());
        existing.setDate(request.getDate());
        existing.setCategory(request.getCategory());
        existing.setDescription(request.getDescription());
        return toResponse(expenseRepository.save(existing));
    }

    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    private ExpenseResponse toResponse(Expense expense) {
        ExpenseResponse response = new ExpenseResponse();
        response.setId(expense.getId());
        response.setTitle(expense.getTitle());
        response.setAmount(expense.getAmount());
        response.setDate(expense.getDate());
        response.setCategory(expense.getCategory());
        response.setDescription(expense.getDescription());
        response.setUserId(expense.getUser().getId());
        return response;
    }
}