package com.IhorHliebov.server.controller.budgets;

import com.IhorHliebov.server.dto.budgets.BudgetAlreadyExistsException;
import com.IhorHliebov.server.dto.budgets.BudgetConflictResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.YearMonth;

@RestControllerAdvice
public class BudgetExceptionHandler {

    @ExceptionHandler(BudgetAlreadyExistsException.class)
    public ResponseEntity<BudgetConflictResponse> handleBudgetAlreadyExists(BudgetAlreadyExistsException ex) {
        YearMonth ym = extractYearMonthFromMessage(ex.getMessage());
        BudgetConflictResponse body = new BudgetConflictResponse(
                "BUDGET_ALREADY_EXISTS",
                ex.getMessage(),
                ym.getYear(),
                ym.getMonthValue()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    private YearMonth extractYearMonthFromMessage(String message) {
        try {
            String[] parts = message.replaceAll("[^0-9-]", "").split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            return YearMonth.of(year, month);
        } catch (Exception e) {
            return YearMonth.now();
        }
    }
}
