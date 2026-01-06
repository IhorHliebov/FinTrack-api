package com.IhorHliebov.server.dto.budgets;

import com.IhorHliebov.server.model.budgets.Budget;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Accessors(chain = true)
public class BudgetDTO {

    private String id;
    @NotNull
    private LocalDate date;
    private BigDecimal monthIncome;
    private BigDecimal actualBalance;
    private BigDecimal spending;
    private BigDecimal amountToSave;
    private BigDecimal freeMoney;
    private BigDecimal dailyBudget;

    public static BudgetDTO fromEntity(Budget budget) {
        BudgetDTO budgetDTO = new BudgetDTO();
        budgetDTO.setId(budget.getId());
        budgetDTO.setDate(budget.getDate());
        budgetDTO.setMonthIncome(budget.getMonthIncome());
        budgetDTO.setActualBalance(budget.getActualBalance());
        budgetDTO.setSpending(budget.getSpending());
        budgetDTO.setAmountToSave(budget.getAmountToSave());
        budgetDTO.setFreeMoney(budget.getFreeMoney());
        budgetDTO.setDailyBudget(budget.getDailyBudget());
        return budgetDTO;
    }

    public Budget mergeEntity(Budget budget) {
       budget.setId(id);
       budget.setDate(date);
       budget.setMonthIncome(monthIncome);
       budget.setActualBalance(actualBalance);
       budget.setSpending(spending);
       budget.setAmountToSave(amountToSave);
       budget.setFreeMoney(freeMoney);
       budget.setDailyBudget(dailyBudget);
        return budget;
    }
}