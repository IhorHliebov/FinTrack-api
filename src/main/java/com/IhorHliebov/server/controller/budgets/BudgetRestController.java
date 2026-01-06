package com.IhorHliebov.server.controller.budgets;

import com.IhorHliebov.server.dto.budgets.BudgetDTO;
import com.IhorHliebov.server.service.budgets.BudgetsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/budgets")
@RequiredArgsConstructor
public class BudgetRestController {

    private final BudgetsService budgetsService;

    @PostMapping
    public BudgetDTO setupBudget(@RequestBody BudgetDTO request,
                                 @RequestParam(name = "force", defaultValue = "false") boolean force) {
        return budgetsService.createOrUpdateBudget(request, force);
    }

    @GetMapping
    public BudgetDTO getBudget(@RequestParam int year, @RequestParam int month) {
        return budgetsService.getBudgetForMonth(year, month);
    }
}
