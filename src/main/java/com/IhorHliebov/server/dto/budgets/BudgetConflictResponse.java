package com.IhorHliebov.server.dto.budgets;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BudgetConflictResponse {
    private String code;
    private String message;
    private int year;
    private int month;
}
