package com.smartexpense.smartExpense.service;




import com.smartexpense.smartExpense.model.Expense;
import com.smartexpense.smartExpense.model.User;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExpenseService {
    Expense addExpense(Expense expense);
    List<Expense> getExpensesByUser(User user, LocalDate start, LocalDate end);
    Optional<Expense> getExpenseById(Long id);
    Expense updateExpense(Expense expense);
    void deleteExpense(Long id);
}

