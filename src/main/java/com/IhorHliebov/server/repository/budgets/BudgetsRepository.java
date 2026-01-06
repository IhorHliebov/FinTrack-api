package com.IhorHliebov.server.repository.budgets;

import com.IhorHliebov.server.model.budgets.Budget;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface BudgetsRepository extends MongoRepository<Budget, String> {

    Optional<Budget> findFirstByDateOrderByIdDesc(LocalDate date);

}
