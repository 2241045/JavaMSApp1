package com.stat.statementservice.service;

import com.stat.statementservice.exceptions.StatementException;
import com.stat.statementservice.models.AccountHolder;
import com.stat.statementservice.models.Statement;
import com.stat.statementservice.models.Txn;
import com.stat.statementservice.models.TxnType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.TreeSet;

@Service
public class StatementServiceimple implements StatementService{

    @Autowired
    ProfilesClient profilesClient;

    @Autowired
    TxnClient  txnclint;

    @Override
    public Statement getStatement(long ahId, LocalDate start, LocalDate end) throws StatementException {

        if(!profilesClient.CheckAccountHolderExisits(ahId)) throw new StatementException("Accountdoes not Exisit");
        AccountHolder ah=profilesClient.getAccountholder(ahId);
        List<Txn> txns=txnclint.getTxns(ahId,start,end);
        ah.setCurrentBalance(txnclint.getBalance(ahId));
        double totalcredit=computeTotal(txns,TxnType.CREDIT);
        double totalDebit=computeTotal(txns,TxnType.DEBIT);
        double statbalance=totalcredit-totalDebit;
                return new Statement(ah,new TreeSet<>(txns),totalcredit,totalDebit,statbalance,start,end);
    }

    private double computeTotal(List<Txn> txns, TxnType txnType)
    {
        return txns.stream().filter(t->t.getType()==txnType).mapToDouble(Txn::getAmount).sum();
    }
}
