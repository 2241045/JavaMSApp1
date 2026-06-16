package com.stat.statementservice.service;

import com.stat.statementservice.models.Txn;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.List;

    @FeignClient(name="txns")
    @LoadBalancerClient(name="txns")
    public interface TxnClient
    {
        @GetMapping("/{ahId}/{start}/{end}")
        List<Txn> getTxns(@PathVariable("ahId")long ahid,
        @PathVariable("start") @DateTimeFormat(iso= DateTimeFormat.ISO.DATE)
        LocalDate start,
        @PathVariable("end") @DateTimeFormat(iso= DateTimeFormat.ISO.DATE)
    LocalDate end);
@GetMapping("/{ahId}/balance")
        double getBalance(@PathVariable("ahId") long ahId);
    }


