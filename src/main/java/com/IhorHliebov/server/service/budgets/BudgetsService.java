package com.IhorHliebov.server.service.budgets;

import com.IhorHliebov.server.dto.budgets.BudgetDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

@Validated
public interface BudgetsService {

    BudgetDTO createOrUpdateBudget(@NotNull @Valid BudgetDTO request);

    BudgetDTO createOrUpdateBudget(@NotNull @Valid BudgetDTO request, boolean force);

    BudgetDTO getBudgetForMonth(int year, int month);

    Optional<BudgetDTO> findBudgetForMonth(int year, int month);
}
