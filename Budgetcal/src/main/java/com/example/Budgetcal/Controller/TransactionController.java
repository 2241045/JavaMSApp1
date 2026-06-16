package com.example.Budgetcal.Controller;

import com.example.Budgetcal.Entity.Transaction;
import com.example.Budgetcal.Service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public Transaction create(@RequestParam UUID accountId,
                              @RequestParam double amount,
                              @RequestParam String type) {

        return transactionService.createTransaction(accountId, amount, type);
    }
}
