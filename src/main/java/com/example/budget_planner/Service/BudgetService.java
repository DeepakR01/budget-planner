// BudgetService.java
package com.example.budget_planner.Service;

import com.example.budget_planner.Model.Budget;
import com.example.budget_planner.Repository.BudgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    public Budget createBudget(Double amount) {
        Budget budget = new Budget();
        budget.setTotalAmount(amount);
        budget.setRemainingAmount(amount);
        budget.setCreatedAt(LocalDateTime.now());
        budget.setUpdatedAt(LocalDateTime.now());
        return budgetRepository.save(budget);
    }

    public Budget updateBudget(Double amount) {
        Budget budget = getCurrentBudget();
        budget.setTotalAmount(amount);
        budget.setRemainingAmount(amount);
        budget.setUpdatedAt(LocalDateTime.now());
        return budgetRepository.save(budget);
    }

    public Budget getCurrentBudget() {
        return budgetRepository.findFirstByOrderByCreatedAtDesc()
                .orElseThrow(() -> new RuntimeException("No budget found"));
    }

    public Budget subtractFromBudget(Double amount) {
        Budget budget = getCurrentBudget();
        double newRemaining = budget.getRemainingAmount() - amount;
        if (newRemaining < 0) {
            throw new RuntimeException("Insufficient budget");
        }
        budget.setRemainingAmount(newRemaining);
        budget.setUpdatedAt(LocalDateTime.now());
        return budgetRepository.save(budget);
    }
}
