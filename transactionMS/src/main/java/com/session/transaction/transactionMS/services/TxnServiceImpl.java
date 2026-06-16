package com.session.transaction.transactionMS.services;


import java.time.LocalDate;
import java.util.List;

import com.session.transaction.transactionMS.entities.Txn;
import com.session.transaction.transactionMS.exception.AccountHolderException;
import com.session.transaction.transactionMS.exception.TxnException;

public interface TxnServiceImpl {
    double getBalance(Long ahId) throws AccountHolderException;
    List<Txn> getPeriodicTxnsByAhId(Long ahId,LocalDate start,LocalDate end) throws AccountHolderException;
    Txn getById(Long txnId);
    Txn add(Txn txn) throws AccountHolderException,TxnException;
    Txn update(Txn txn) throws AccountHolderException,TxnException;
    void deleteById(Long txnId) throws TxnException;
}
