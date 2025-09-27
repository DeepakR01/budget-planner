// PredictionService.java
package com.example.budget_planner.Service;

import com.example.budget_planner.Model.BudgetSummary;
import com.example.budget_planner.Model.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class PredictionService {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private BudgetService budgetService;

    public BudgetSummary getBudgetSummary() {
        BudgetSummary summary = new BudgetSummary();

        // Get current budget
        var budget = budgetService.getCurrentBudget();
        summary.setTotalBudget(budget.getTotalAmount());
        summary.setRemainingBudget(budget.getRemainingAmount());
        summary.setTotalSpent(budget.getTotalAmount() - budget.getRemainingAmount());

        // Calculate prediction
        List<Expense> last30DaysExpenses = expenseService.getExpensesByDateRange(
                LocalDate.now().minusDays(30),
                LocalDate.now()
        );

        double totalSpentLast30Days = last30DaysExpenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        if (totalSpentLast30Days > 0) {
            double dailySpendingRate = totalSpentLast30Days / 30;
            summary.setDailySpendingRate(dailySpendingRate);

            if (dailySpendingRate > 0) {
                long daysUntilExhaustion = (long) Math.ceil(budget.getRemainingAmount() / dailySpendingRate);
                LocalDate exhaustionDate = LocalDate.now().plusDays(daysUntilExhaustion);
                summary.setPredictedExhaustionDate(exhaustionDate);

                summary.setPredictionMessage(String.format(
                        "At your current spending rate of $%.2f per day, your budget will be exhausted on %s",
                        dailySpendingRate, exhaustionDate.toString()
                ));
            } else {
                summary.setPredictionMessage("No recent spending detected. Budget is safe.");
            }
        } else {
            summary.setPredictionMessage("No expenses in the last 30 days. Cannot predict exhaustion date.");
        }

        return summary;
    }
}
