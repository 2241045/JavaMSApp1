package com.stat.statementservice.service;

import com.stat.statementservice.exceptions.StatementException;
import com.stat.statementservice.models.Statement;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public interface StatementService {
    Statement getStatement(long ahId, LocalDate start,LocalDate end) throws StatementException;
}
