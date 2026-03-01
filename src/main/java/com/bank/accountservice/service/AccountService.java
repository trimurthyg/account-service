package com.bank.accountservice.service;


import com.bank.accountservice.dto.CreateAccountRequest;
import com.bank.accountservice.entity.Account;

import java.math.BigDecimal;

public interface AccountService {

    Account createAccount(CreateAccountRequest request);

    Account getAccount(Long accountId);

    void deposit(Long accountId, BigDecimal amount);

    void withdraw(Long accountId, BigDecimal amount);
}
