package com.example.Budgetcal.Service;

import com.example.Budgetcal.Entity.Transaction;
import com.example.Budgetcal.Repository.TrasactionRepos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StatementService {

    private final TrasactionRepos transactionRepo;

    public List<Transaction> getStatement(UUID accountId,
                                          LocalDateTime from,
                                          LocalDateTime to) {

        return transactionRepo.findByAccountIdAndDateBetween(accountId, from, to);
    }
}
