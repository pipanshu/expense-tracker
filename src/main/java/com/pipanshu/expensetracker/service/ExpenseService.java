package com.pipanshu.expensetracker.service;

import com.pipanshu.expensetracker.model.Expense;
import com.pipanshu.expensetracker.repository.ExpenseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;

    public Expense createExpense(Expense expense){
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses(Long userId){
        return expenseRepository.findByUserId(userId);
    }

    public Expense getExpenseById(Long id){
        return expenseRepository.findById(id).orElseThrow(()->new RuntimeException("Expense not found with id: " + id));
    }

    public Expense updateExpense(Long id, Expense updated){
        Expense existing = getExpenseById(id);
        existing.setTitle(updated.getTitle());
        existing.setAmount(updated.getAmount());
        existing.setDate(updated.getDate());
        existing.setCategory(updated.getCategory());
        existing.setDescription(updated.getDescription());
        return expenseRepository.save(existing);
    }

    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
}
