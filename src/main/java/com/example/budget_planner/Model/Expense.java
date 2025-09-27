// Expense.java
package com.example.budget_planner.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;

@Data
@Document(collection = "expenses")
public class Expense {
    @Id
    private String id;
    private String itemName;
    private Double amount;
    private LocalDate date;
    private String category;
    private String description;
}
