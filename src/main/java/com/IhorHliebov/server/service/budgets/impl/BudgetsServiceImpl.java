package com.IhorHliebov.server.service.budgets.impl;

import com.IhorHliebov.server.dto.budgets.BudgetAlreadyExistsException;
import com.IhorHliebov.server.dto.budgets.BudgetDTO;
import com.IhorHliebov.server.model.budgets.Budget;
import com.IhorHliebov.server.repository.budgets.BudgetsRepository;
import com.IhorHliebov.server.service.budgets.BudgetsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BudgetsServiceImpl implements BudgetsService {

    private final BudgetsRepository budgetRepository;

    @Override
    public BudgetDTO createOrUpdateBudget(BudgetDTO request) {
        return createOrUpdateBudget(request, false);
    }

    @Override
    public BudgetDTO createOrUpdateBudget(BudgetDTO dto, boolean force) {

        YearMonth ym = YearMonth.from(dto.getDate());
        LocalDate monthStart = ym.atDay(1);

        Budget existing = budgetRepository.findFirstByDateOrderByIdDesc(monthStart).orElse(null);

        if (existing != null && !force) {
            throw new BudgetAlreadyExistsException("Budget already exists for " + ym.getYear() + "-" + ym.getMonthValue());
        }

        int daysInMonth = ym.lengthOfMonth();

        BigDecimal monthIncome = dto.getMonthIncome() == null ? BigDecimal.ZERO : dto.getMonthIncome();
        BigDecimal spending = dto.getSpending() == null ? BigDecimal.ZERO : dto.getSpending();
        BigDecimal amountToSave = dto.getAmountToSave() == null ? BigDecimal.ZERO : dto.getAmountToSave();

        BigDecimal freeMoney = monthIncome
                .subtract(spending)
                .subtract(amountToSave);

        BigDecimal dailyBudget = freeMoney.divide(BigDecimal.valueOf(daysInMonth), 2, RoundingMode.DOWN);

        dto.setDate(monthStart);
        dto.setFreeMoney(freeMoney);
        dto.setDailyBudget(dailyBudget);

        Budget budget = existing != null ? existing : new Budget();

        dto.mergeEntity(budget);
        budget.setDate(monthStart);

        budgetRepository.save(budget);

        return BudgetDTO.fromEntity(budget);
    }

    @Override
    public BudgetDTO getBudgetForMonth(int year, int month) {
        return findBudgetForMonth(year, month)
                .orElseThrow(() -> new RuntimeException("Budget not found for " + year + "-" + month));
    }

    @Override
    public Optional<BudgetDTO> findBudgetForMonth(int year, int month) {
        LocalDate monthStart = LocalDate.of(year, month, 1);
        return budgetRepository.findFirstByDateOrderByIdDesc(monthStart)
                .map(BudgetDTO::fromEntity);
    }
}
