package com.session.profile.demo.services;


import com.session.profile.demo.entities.AccountHolder;
import com.session.profile.demo.exceptions.AccountHolderException;

import java.util.List;

public interface AccountHolderService {
    AccountHolder add(AccountHolder ah) throws AccountHolderException;
    AccountHolder update(AccountHolder ah) throws AccountHolderException;
    void deleteById(Long ahId) throws AccountHolderException;
    AccountHolder getById(Long ahId);
    List<AccountHolder> getAll();
    boolean existsById(Long ahId);
    void deleteAll();

}