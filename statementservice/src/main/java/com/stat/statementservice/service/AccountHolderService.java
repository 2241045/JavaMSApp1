package com.stat.statementservice.service;

import com.stat.statementservice.models.AccountHolder;
import com.stat.statementservice.exceptions.AccountHolderException;

import java.util.List;

public interface AccountHolderService {
    AccountHolder add(AccountHolder ah) throws AccountHolderException;
    AccountHolder update(AccountHolder ah) throws AccountHolderException;
    void deleteById(Long ahId) throws AccountHolderException;
    AccountHolder getById(Long ahId);
    List<AccountHolder> getAll();
    boolean existsById(Long ahId);
}