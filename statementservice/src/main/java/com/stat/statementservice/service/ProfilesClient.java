package com.stat.statementservice.service;

import com.stat.statementservice.models.AccountHolder;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="profile")
@LoadBalancerClient(name="profiles")
public interface ProfilesClient {

    @GetMapping("/{ahId/exists")
    Boolean CheckAccountHolderExisits(@PathVariable("ahId") Long ahId);
    @GetMapping("/{ahId}")
    AccountHolder getAccountholder(@PathVariable("ahId") Long ahId);
}
