package com.task.fintech.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.task.fintech.model.entity.Transaction;
import com.task.fintech.service.TransactionService;

import java.time.LocalDate;
import java.util.List;

import jakarta.transaction.InvalidTransactionException;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/AllTransactions")
    public List<Transaction> getTransactions(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate date){
        return transactionService.getTransactions(type, date);
    }

    @PostMapping("/AddTransaction")
    public  ResponseEntity<?> addTransaction(@Valid @RequestBody Transaction transaction , BindingResult result) throws InvalidTransactionException {
        //  if (result.hasErrors()) {
        //     String errorMessage = result.getFieldError().getDefaultMessage();
        //     return ResponseEntity.badRequest().body(errorMessage);
        // }
        // Transaction saved = transactionService.addTransaction(transaction);
        // return ResponseEntity.ok(saved);
            if (transaction.getAmount() < 0) {
        throw new InvalidTransactionException("Amount must be positive");
    }

    Transaction saved = transactionService.addTransaction(transaction);
    return ResponseEntity.status(201).body(saved);
    }

}
