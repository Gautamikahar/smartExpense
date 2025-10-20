package com.smartexpense.smartExpense.service.impl;

import com.smartexpense.smartExpense.model.Category;
import com.smartexpense.smartExpense.model.Expense;
import com.smartexpense.smartExpense.model.User;
import com.smartexpense.smartExpense.repository.CategoryRepository;
import com.smartexpense.smartExpense.repository.ExpenseRepository;
import com.smartexpense.smartExpense.repository.UserRepository;
import com.smartexpense.smartExpense.service.ExpenseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository,
                              UserRepository userRepository,
                              CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Expense addExpense(Expense expense) {
        // Attach managed User and Category before saving
        User user = userRepository.findById(expense.getUser().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Category category = categoryRepository.findById(expense.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        expense.setUser(user);
        expense.setCategory(category);

        Expense saved = expenseRepository.save(expense);

        // Re-fetch to ensure full entity is loaded
        return expenseRepository.findById(saved.getId())
                .orElseThrow(() -> new RuntimeException("Expense not found after save"));
    }

    @Override
    public Expense updateExpense(Expense expense) {
        Expense existing = expenseRepository.findById(expense.getId())
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        existing.setAmount(expense.getAmount());
        existing.setDescription(expense.getDescription());
        existing.setDate(expense.getDate());

        // Update Category if changed
        if (expense.getCategory() != null) {
            Category category = categoryRepository.findById(expense.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            existing.setCategory(category);
        }

        return expenseRepository.save(existing);
    }

    @Override
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    @Override
    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    @Override
    public List<Expense> getExpensesByUser(User user, LocalDate start, LocalDate end) {
        return expenseRepository.findByUserAndDateBetween(user, start, end);
    }
}
