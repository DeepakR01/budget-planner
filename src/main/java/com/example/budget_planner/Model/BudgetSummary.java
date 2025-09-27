// BudgetSummary.java
package com.example.budget_planner.Model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BudgetSummary {
    private Double totalBudget;
    private Double remainingBudget;
    private Double totalSpent;
    private LocalDate predictedExhaustionDate;
    private String predictionMessage;
    private Double dailySpendingRate;
}
