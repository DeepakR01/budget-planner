// BudgetRepository.java
package com.example.budget_planner.Repository;

import com.example.budget_planner.Model.Budget;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface BudgetRepository extends MongoRepository<Budget, String> {
    Optional<Budget> findFirstByOrderByCreatedAtDesc();
}
