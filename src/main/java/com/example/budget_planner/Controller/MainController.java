// MainController.java
package com.example.budget_planner.Controller;

import com.example.budget_planner.Model.BudgetSummary;
import com.example.budget_planner.Service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @Autowired
    private PredictionService predictionService;

    @GetMapping("/")
    public String index(Model model) {
        try {
            BudgetSummary summary = predictionService.getBudgetSummary();
            model.addAttribute("summary", summary);
        } catch (Exception e) {
            model.addAttribute("summary", new BudgetSummary());
        }
        return "index";
    }
}
