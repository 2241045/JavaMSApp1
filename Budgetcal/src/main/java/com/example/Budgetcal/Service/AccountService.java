package com.example.Budgetcal.Service;

import com.example.Budgetcal.Entity.Account;
import com.example.Budgetcal.Exception.ResourceNotFoundException;
import com.example.Budgetcal.Repository.AccountRepository;
import com.example.Budgetcal.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import com.example.Budgetcal.Entity.User;
import org.springframework.stereotype.Service;
import com.example.Budgetcal.Controller.GlobalException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final UserRepository userRepo;
    private final AccountRepository accountRepo;

    public Account createAccount(UUID userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Account account = new Account();
        account.setAccountNumber(UUID.randomUUID().toString());
        account.setCurrentBalance(0);
        account.setUser(user);

        return accountRepo.save(account);
    }
}
