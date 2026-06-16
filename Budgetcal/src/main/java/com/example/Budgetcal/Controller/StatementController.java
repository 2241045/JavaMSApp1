package com.example.Budgetcal.Controller;

import com.example.Budgetcal.Entity.Transaction;
import com.example.Budgetcal.Service.StatementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/statements")
@RequiredArgsConstructor
public class StatementController {

    private final StatementService statementService;

    @GetMapping("/{accountId}")
    public List<Transaction> getStatement(
            @PathVariable UUID accountId,
            @RequestParam String from,
            @RequestParam String to) {

        return statementService.getStatement(
                accountId,
                LocalDateTime.parse(from),
                LocalDateTime.parse(to)
        );
    }
}
