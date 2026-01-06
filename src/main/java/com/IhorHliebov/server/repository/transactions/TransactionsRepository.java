package com.IhorHliebov.server.repository.transactions;

import com.IhorHliebov.server.model.transactions.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

public interface TransactionsRepository extends MongoRepository<Transaction, String> {

List<Transaction> findByDateBetween(LocalDate from, LocalDate to);
List<Transaction> findByDate(LocalDate date);
}
