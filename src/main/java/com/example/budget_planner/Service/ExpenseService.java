// ExpenseService.java
package com.example.budget_planner.Service;

import com.example.budget_planner.Model.Expense;
import com.example.budget_planner.Repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private BudgetService budgetService;

    public Expense addExpense(Expense expense) {
        expense.setDate(LocalDate.now());
        Expense savedExpense = expenseRepository.save(expense);

        // Subtract from budget
        budgetService.subtractFromBudget(expense.getAmount());

        return savedExpense;
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAllByOrderByDateDesc();
    }

    public List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByDateBetween(startDate, endDate);
    }

    public List<Expense> searchExpenses(String query) {
        return expenseRepository.findByItemNameContainingIgnoreCase(query);
    }
}
