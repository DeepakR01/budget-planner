// ExpenseRepository.java
package com.example.budget_planner.Repository;

import com.example.budget_planner.Model.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends MongoRepository<Expense, String> {
    List<Expense> findAllByOrderByDateDesc();

    @Query("{'date': {$gte: ?0, $lte: ?1}}")
    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);

    List<Expense> findByItemNameContainingIgnoreCase(String itemName);
}
