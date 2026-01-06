package com.IhorHliebov.server.controller.transactions;

import com.IhorHliebov.server.dto.transactions.TransactionDTO;
import com.IhorHliebov.server.model.transactions.Transaction;
import com.IhorHliebov.server.repository.transactions.TransactionsRepository;
import com.IhorHliebov.server.service.transactions.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/transactions")
@CrossOrigin(origins = "http://localhost:3000")
public class TransactionsRestController {

    @Autowired
    private TransactionsService transactionsService;

    @PostMapping("/create")
    public ResponseEntity<String> create(@RequestBody TransactionDTO transactionDTO) { // Ми очікуємо, що в цей енд-поінт, прийде обєкт TransactionDTO.
        String savedTransactionId = transactionsService.create(transactionDTO);
        return ResponseEntity.ok(savedTransactionId); // Повертаємо id збереженої транзакції
    }

    @GetMapping("/find-all")
    public ResponseEntity<List<TransactionDTO>> findAll(){
        List<TransactionDTO> allTransactions = transactionsService.findAll();
        return ResponseEntity.ok(allTransactions);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<TransactionDTO> update(@PathVariable String id, @RequestBody TransactionDTO dto) {
        TransactionDTO updatedTransaction = transactionsService.update(id, dto);
        if (updatedTransaction != null) {
            return ResponseEntity.ok(updatedTransaction);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id) {
        transactionsService.delete(id);
    }
}