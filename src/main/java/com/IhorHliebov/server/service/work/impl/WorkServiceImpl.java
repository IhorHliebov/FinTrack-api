package com.IhorHliebov.server.service.work.impl;

import com.IhorHliebov.server.dto.budgets.BudgetDTO;
import com.IhorHliebov.server.dto.work.DaySummarySpendDTO;
import com.IhorHliebov.server.dto.work.WorkDTO;
import com.IhorHliebov.server.model.transactions.Transaction;
import com.IhorHliebov.server.model.transactions.TransactionType;
import com.IhorHliebov.server.repository.transactions.TransactionsRepository;
import com.IhorHliebov.server.service.budgets.BudgetsService;
import com.IhorHliebov.server.service.work.WorkService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkServiceImpl implements WorkService {

    private final BudgetsService budgetsService;
    private final TransactionsRepository transactionsRepository;

    @Override
    public WorkDTO getDashboard(int year, int month) {

        LocalDate today = LocalDate.now();
        YearMonth ym = YearMonth.of(year, month);
        LocalDate from = ym.atDay(1);
        LocalDate to = ym.atEndOfMonth();

        BudgetDTO budget = budgetsService.findBudgetForMonth(year, month).orElse(null);

        List<Transaction> transactions = transactionsRepository.findByDateBetween(from, to);

        BigDecimal totalIncomeByTransactions = BigDecimal.ZERO;
        BigDecimal totalSpendingByTransactions = BigDecimal.ZERO;
        BigDecimal spentToday = BigDecimal.ZERO;

        for (Transaction t : transactions) {
            boolean isToday = t.getDate().equals(today);

            if (t.getType() == TransactionType.EARNING) {
                totalIncomeByTransactions = totalIncomeByTransactions.add(t.getAmount());
            } else if (t.getType() == TransactionType.SPENDING) {
                totalSpendingByTransactions = totalSpendingByTransactions.add(t.getAmount());
                if (isToday) {
                    spentToday = spentToday.add(t.getAmount());
                }
            }
        }

        BigDecimal dailyBudget = budget == null || budget.getDailyBudget() == null ? BigDecimal.ZERO : budget.getDailyBudget();
        BigDecimal actualBalance = budget == null || budget.getActualBalance() == null ? BigDecimal.ZERO : budget.getActualBalance();
        BigDecimal monthIncomeFromBudget = budget == null || budget.getMonthIncome() == null ? BigDecimal.ZERO : budget.getMonthIncome();

        BigDecimal todayCanSpend = dailyBudget.subtract(spentToday);
        if (todayCanSpend.compareTo(BigDecimal.ZERO) < 0) {
            todayCanSpend = BigDecimal.ZERO;
        }

        BigDecimal currentBalance = actualBalance
                .add(totalIncomeByTransactions)
                .subtract(totalSpendingByTransactions);

        List<DaySummarySpendDTO> days = buildDaysSummary(ym, transactions);

        WorkDTO dto = new WorkDTO();
        dto.setTodayCanSpend(todayCanSpend);
        dto.setCurrentBalance(currentBalance);
        dto.setMonthIncome(monthIncomeFromBudget);
        dto.setMonthSpending(totalSpendingByTransactions);
        dto.setDays(days);

        return dto;
    }

    private List<DaySummarySpendDTO> buildDaysSummary(YearMonth ym, List<Transaction> transactions) {

        int daysInMonth = ym.lengthOfMonth();
        List<DaySummarySpendDTO> result = new ArrayList<>();

        for (int day = 1; day <= daysInMonth; day++) {
            LocalDate date = ym.atDay(day);
            BigDecimal income = BigDecimal.ZERO;
            BigDecimal spending = BigDecimal.ZERO;

            for (Transaction t : transactions) {
                if (t.getDate().equals(date)) {
                    if (t.getType() == TransactionType.EARNING) {
                        income = income.add(t.getAmount());
                    } else {
                        spending = spending.add(t.getAmount());
                    }
                }
            }

            DaySummarySpendDTO dto = new DaySummarySpendDTO();
            dto.setDate(date);
            dto.setIncome(income);
            dto.setSpending(spending);

            result.add(dto);
        }

        return result;
    }
}
