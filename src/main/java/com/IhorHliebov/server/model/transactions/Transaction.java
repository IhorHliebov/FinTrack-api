package com.IhorHliebov.server.model.transactions;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Accessors(chain = true)
@Document(collection = "transactions")
public class Transaction {
    @Id
    private String id;
    private BigDecimal amount;
    private LocalDate date;
    private TransactionCategory category;
    private TransactionInterval interval;
    private TransactionType type;
    private String description;
}
