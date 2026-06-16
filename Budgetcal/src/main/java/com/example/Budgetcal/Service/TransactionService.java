package com.example.Budgetcal.Service;

import com.example.Budgetcal.Entity.Account;
import com.example.Budgetcal.Entity.Transaction;
import com.example.Budgetcal.Repository.AccountRepository;
import com.example.Budgetcal.Repository.TrasactionRepos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TrasactionRepos transactionRepo;
    private final AccountRepository accountRepo;

    public Transaction createTransaction(UUID accountId, double amount, String type) {

        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if ("DEBIT".equalsIgnoreCase(type)) {
            if (account.getCurrentBalance() < amount) {
                throw new RuntimeException("Insufficient balance");
            }
            account.setCurrentBalance(account.getCurrentBalance() - amount);
        } else {
            account.setCurrentBalance(account.getCurrentBalance() + amount);
        }

        Transaction txn = new Transaction();
        txn.setDate(LocalDateTime.now());
        txn.setAmount(amount);
        txn.setType(type);
        txn.setAccount(account);

        accountRepo.save(account);
        return transactionRepo.save(txn);
    }
}

