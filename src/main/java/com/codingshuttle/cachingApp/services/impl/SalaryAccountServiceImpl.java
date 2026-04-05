package com.codingshuttle.cachingApp.services.impl;

import com.codingshuttle.cachingApp.entities.Employee;
import com.codingshuttle.cachingApp.entities.SalaryAccount;
import com.codingshuttle.cachingApp.repositories.SalaryAccountRepository;
import com.codingshuttle.cachingApp.services.SalaryAccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(propagation = Propagation.REQUIRED)
public class SalaryAccountServiceImpl implements SalaryAccountService {

    private final SalaryAccountRepository salaryAccountRepository;
    private final String CACHE_NAME = "salaryAccounts";

    @Override
    public void createAccount(Employee employee) {
        SalaryAccount salaryAccount = SalaryAccount.builder()
                .balance(BigDecimal.ZERO)
                .build();
        salaryAccountRepository.save(salaryAccount);
    }

    @Override
    @Cacheable(cacheNames = CACHE_NAME, key = "#accountId")
    public SalaryAccount getAccount(Long accountId) {
        log.info("Fetching salary account with id: {}", accountId);
        return salaryAccountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Override
    @CachePut(cacheNames = CACHE_NAME, key = "#accountId")
    @Transactional
    public SalaryAccount incrementBalance(Long accountId) {
        SalaryAccount salaryAccount = salaryAccountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        BigDecimal newBalance = salaryAccount.getBalance().add(BigDecimal.valueOf(1L));
        salaryAccount.setBalance(newBalance);

        return salaryAccountRepository.save(salaryAccount);
    }
}