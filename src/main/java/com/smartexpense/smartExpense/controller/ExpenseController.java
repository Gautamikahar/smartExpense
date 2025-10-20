package com.smartexpense.smartExpense.controller;

import com.smartexpense.smartExpense.dto.ExpenseDto;
import com.smartexpense.smartExpense.model.Expense;
import com.smartexpense.smartExpense.model.User;
import com.smartexpense.smartExpense.service.CategoryService;
import com.smartexpense.smartExpense.service.ExpenseService;
import com.smartexpense.smartExpense.service.UserService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;
    private final UserService userService;
    private final CategoryService categoryService;

    public ExpenseController(ExpenseService expenseService, UserService userService, CategoryService categoryService) {
        this.expenseService = expenseService;
        this.userService = userService;
        this.categoryService = categoryService;
    }

    // ======== REST API ========
    @GetMapping("/api/{userId}")
    @ResponseBody
    public List<ExpenseDto> getExpensesByUser(@PathVariable Long userId,
                                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
                                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        User user = userService.findById(userId).orElseThrow();
        return expenseService.getExpensesByUser(user, start, end)
                .stream()
                .map(ExpenseDto::fromEntity)
                .collect(Collectors.toList());
    }

    @PostMapping("/api")
    @ResponseBody
    public ExpenseDto addExpense(@RequestBody Expense expense) {
        Expense saved = expenseService.addExpense(expense);
        return ExpenseDto.fromEntity(saved);
    }

    @PutMapping("/api/{id}")
    @ResponseBody
    public ExpenseDto updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
        Expense updated = expenseService.updateExpense(expense);
        return ExpenseDto.fromEntity(updated);
    }

    @DeleteMapping("/api/{id}")
    @ResponseBody
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }

    // ======== Thymeleaf Views ========
    @GetMapping
    public String listExpenses(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName()).orElseThrow();
        List<Expense> expenses = expenseService.getExpensesByUser(user, LocalDate.now().minusMonths(1), LocalDate.now());
        model.addAttribute("expenses", expenses);
        return "expenses/list";
    }

    @GetMapping("/add")
    public String showAddExpenseForm(Model model) {
        model.addAttribute("expense", new Expense());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "expenses/add";
    }

    @PostMapping("/add")
    public String addExpenseForm(@ModelAttribute("expense") Expense expense, Principal principal) {
        User user = userService.findByEmail(principal.getName()).orElseThrow();
        expense.setUser(user);
        expenseService.addExpense(expense);
        return "redirect:/expenses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Expense expense = expenseService.getExpenseById(id).orElseThrow();
        model.addAttribute("expense", expense);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "expenses/edit";
    }

    @PostMapping("/edit/{id}")
    public String editExpenseForm(@PathVariable Long id, @ModelAttribute("expense") Expense expense) {
        expense.setId(id);
        expenseService.updateExpense(expense);
        return "redirect:/expenses";
    }

    @GetMapping("/delete/{id}")
    public String deleteExpenseForm(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return "redirect:/expenses";
    }
}
