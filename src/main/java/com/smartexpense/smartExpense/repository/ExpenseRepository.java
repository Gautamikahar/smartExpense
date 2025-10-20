package com.smartexpense.smartExpense.repository;


import com.smartexpense.smartExpense.model.Expense;
import com.smartexpense.smartExpense.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUserAndDateBetween(User user, LocalDate start, LocalDate end);
}
