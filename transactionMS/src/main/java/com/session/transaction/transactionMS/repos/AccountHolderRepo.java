package com.session.transaction.transactionMS.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.session.transaction.transactionMS.entities.AccountHolder;

public interface AccountHolderRepo extends JpaRepository<AccountHolder,Long> {

}