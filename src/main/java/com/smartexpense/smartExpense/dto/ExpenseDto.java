package com.smartexpense.smartExpense.dto;

import com.smartexpense.smartExpense.model.Expense;

import java.time.LocalDate;

public record ExpenseDto(Long id, String description, Double amount, LocalDate date,
                         String categoryName, String userEmail) {
    public static ExpenseDto fromEntity(Expense e) {
        return new ExpenseDto(
                e.getId(),
                e.getDescription(),
                e.getAmount(),
                e.getDate(),
                e.getCategory().getName(),
                e.getUser().getEmail()
        );
    }
}