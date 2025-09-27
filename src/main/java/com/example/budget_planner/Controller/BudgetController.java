// BudgetController.java
package com.example.budget_planner.Controller;

import com.example.budget_planner.Model.Budget;
import com.example.budget_planner.Model.BudgetSummary;
import com.example.budget_planner.Service.BudgetService;
import com.example.budget_planner.Service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/budget")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @Autowired
    private PredictionService predictionService;

    @GetMapping
    public String showBudgetForm(Model model) {
        try {
            Budget budget = budgetService.getCurrentBudget();
            model.addAttribute("budget", budget);
        } catch (Exception e) {
            model.addAttribute("budget", new Budget());
        }
        return "budget-form";
    }

    @PostMapping
    public String setBudget(@RequestParam Double totalAmount) {
        try {
            budgetService.updateBudget(totalAmount);
        } catch (Exception e) {
            budgetService.createBudget(totalAmount);
        }
        return "redirect:/";
    }

    @GetMapping("/summary")
    public String showBudgetSummary(Model model) {
        BudgetSummary summary = predictionService.getBudgetSummary();
        model.addAttribute("summary", summary);
        return "budget-summary";
    }
}
