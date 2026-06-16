package com.example.Budgetcal.Controller;

import com.example.Budgetcal.Entity.Account;
import com.example.Budgetcal.Repository.AccountRepository;
import com.example.Budgetcal.Service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final AccountRepository accountRepo;

    @PostMapping("/{userId}")
    public Account createAccount(@PathVariable UUID userId) {
        return accountService.createAccount(userId);
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable UUID id) {
        return accountRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }
}

