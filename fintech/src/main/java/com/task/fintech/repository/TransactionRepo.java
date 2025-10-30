package com.task.fintech.repository;
import com.task.fintech.model.entity.Transaction;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction, Integer> {
        List<Transaction> findByType(String type);
    List<Transaction> findByDate(LocalDate date);
    List<Transaction> findByTypeAndDate(String type, LocalDate date);
}
