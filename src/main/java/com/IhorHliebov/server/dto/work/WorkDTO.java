package com.IhorHliebov.server.dto.work;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class WorkDTO {

    private BigDecimal todayCanSpend;
    private BigDecimal currentBalance;
    private BigDecimal monthIncome;
    private BigDecimal monthSpending;

    private List<DaySummarySpendDTO> days;

}

