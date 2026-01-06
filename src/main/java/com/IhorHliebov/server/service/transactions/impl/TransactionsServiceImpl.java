package com.IhorHliebov.server.service.transactions.impl;

import com.IhorHliebov.server.dto.transactions.TransactionDTO;
import com.IhorHliebov.server.model.transactions.Transaction;
import com.IhorHliebov.server.repository.transactions.TransactionsRepository;
import com.IhorHliebov.server.service.transactions.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionsServiceImpl implements TransactionsService {

    @Autowired
    private TransactionsRepository transactionsRepository;

    @Override
    public String create(TransactionDTO transactionDTO) {
        Transaction transaction = transactionDTO.toEntity();
        Transaction savedTransaction = transactionsRepository.save(transaction);
        return savedTransaction.getId();
    }

    @Override
    public List<TransactionDTO> findAll() {
        List<Transaction> allTransactions = transactionsRepository.findAll();
        return allTransactions.stream().map(TransactionDTO::fromEntity).toList();
    }

    @Override
    public TransactionDTO update(String id, TransactionDTO dto) {
        return transactionsRepository.findById(id)
                .map(transaction -> {
                    Transaction mergedTransaction = dto.mergeEntity(transaction);
                    return TransactionDTO.fromEntity(transactionsRepository.save(mergedTransaction));
                })
                .orElse(null);
    }

    @Override
    public void delete(String id) {
        if (transactionsRepository.existsById(id)){
            transactionsRepository.deleteById(id);
        }
    }

}
