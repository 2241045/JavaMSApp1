package com.session.transaction.transactionMS.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="profiles")
interface ProfileClient {
    @GetMapping
    public Boolean checkAccountHolderExists(@PathVariable("ahId") Long ahId);
}
