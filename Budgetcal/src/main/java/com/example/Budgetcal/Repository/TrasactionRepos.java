package com.example.Budgetcal.Repository;

import com.example.Budgetcal.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TrasactionRepos extends JpaRepository<Transaction, UUID> {
    List<Transaction> findByAccountAccountNumber(UUID accountId);
    Optional<Transaction> findById(UUID accountId);

    List<Transaction> findByAccountIdAndDateBetween(UUID accountId, LocalDateTime from, LocalDateTime to);
}
