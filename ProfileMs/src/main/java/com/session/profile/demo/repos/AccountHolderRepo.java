package com.session.profile.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.session.profile.demo.entities.AccountHolder;

public interface AccountHolderRepo extends JpaRepository<AccountHolder, Long> {

}