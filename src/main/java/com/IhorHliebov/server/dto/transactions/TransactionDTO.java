package com.IhorHliebov.server.dto.transactions;

import com.IhorHliebov.server.model.transactions.Transaction;
import com.IhorHliebov.server.model.transactions.TransactionInterval;
import com.IhorHliebov.server.model.transactions.TransactionCategory;
import com.IhorHliebov.server.model.transactions.TransactionType;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.transaction.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
@Accessors(chain = true)
public class TransactionDTO {
    private String id;
    private BigDecimal amount;
    private LocalDate date;
    private TransactionCategory category;
    private TransactionType type;
    private TransactionInterval interval;
    private String description;

    public Transaction toEntity(){
        Transaction transaction = new Transaction();
        transaction.setId(id);
        transaction.setAmount(amount);
        transaction.setDate(date);
        transaction.setCategory(category);
        transaction.setInterval(interval);
        transaction.setDescription(description);
        transaction.setType(type);
        return transaction;
    }

    public static TransactionDTO fromEntity(Transaction transaction){
        TransactionDTO transactionDTO = new TransactionDTO();
        transactionDTO.setId(transaction.getId());
        transactionDTO.setAmount(transaction.getAmount());
        transactionDTO.setDate(transaction.getDate());
        transactionDTO.setCategory(transaction.getCategory());
        transactionDTO.setInterval(transaction.getInterval());
        transactionDTO.setDescription(transaction.getDescription());
        transactionDTO.setType(transaction.getType());

        return transactionDTO;
    }

    public Transaction mergeEntity(Transaction transaction) {
        if (transaction.getId() == null) {
            transaction.setId(getId());
        }
        transaction.setAmount(getAmount());
        transaction.setDate(getDate());
        transaction.setCategory(getCategory());
        transaction.setInterval(getInterval());
        transaction.setDescription(getDescription());
        transaction.setType(getType());
        return transaction;
    }
}