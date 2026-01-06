package com.IhorHliebov.server.dto.work;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class DaySummarySpendDTO {

    private LocalDate date;
    private BigDecimal income;
    private BigDecimal spending;

}

