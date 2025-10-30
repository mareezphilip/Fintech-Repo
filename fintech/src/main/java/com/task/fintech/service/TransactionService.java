package com.task.fintech.service;

import com.task.fintech.repository.TransactionRepo;
import com.task.fintech.model.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepo transactionRepo;

    public List<Transaction> getTransactions(String type, LocalDate date) {

        if (type != null && date != null) {
            return transactionRepo.findByTypeAndDate(type, date);
        } else if (type != null) {
            return transactionRepo.findByType(type);
        } else if (date != null) {
            return transactionRepo.findByDate(date);
        } else {
            return transactionRepo.findAll();
        }
    }

    public Transaction addTransaction(Transaction transaction) {
        return transactionRepo.save(transaction);
    }
}
