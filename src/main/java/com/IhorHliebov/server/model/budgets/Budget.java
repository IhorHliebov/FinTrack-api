package com.IhorHliebov.server.model.budgets;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Accessors(chain = true)
@Document(collection = "budgets")
public class Budget {

    @Id
    private String id;
    private LocalDate date;
    private BigDecimal monthIncome;
    private BigDecimal actualBalance;
    private BigDecimal spending;
    private BigDecimal amountToSave;
    private BigDecimal freeMoney;
    private BigDecimal dailyBudget;

}
