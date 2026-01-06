package com.IhorHliebov.server.service.transactions;

import com.IhorHliebov.server.dto.transactions.TransactionDTO;

import java.util.List;

public interface TransactionsService {

    String create(TransactionDTO transactionDTO);

    List<TransactionDTO> findAll();

    TransactionDTO update(String id, TransactionDTO dto);

    void delete(String id);

}
