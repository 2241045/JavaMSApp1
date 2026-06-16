package com.example.Budgetcal.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
public class Transaction {

    @Id
    @GeneratedValue
    private UUID id;

    private LocalDateTime date;
    private double amount;
    private String type; // CREDIT / DEBIT

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
}