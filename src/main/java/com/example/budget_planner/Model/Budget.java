// Budget.java
package com.example.budget_planner.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "budgets")
public class Budget {
    @Id
    private String id;
    private Double totalAmount;
    private Double remainingAmount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
