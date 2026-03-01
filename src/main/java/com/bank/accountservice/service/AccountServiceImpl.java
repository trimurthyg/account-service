package com.bank.accountservice.service;


import com.bank.accountservice.dto.CreateAccountRequest;
import com.bank.accountservice.entity.Account;
import com.bank.accountservice.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
  //  private final UserRepository userRepository;


    @Override
    public Account createAccount(CreateAccountRequest request) {
//        User user = userRepository.findById(request.getUserId())
//                .orElseThrow(() -> new RuntimeException("User not found"));

        Account account = Account.builder()
                .accountNumber(generateAccountNumber())
                .accountType(request.getAccountType())
                .balance(BigDecimal.ZERO)
//                .user(user)
                .build();

        return accountRepository.save(account);
    }

    @Override
    public Account getAccount(Long accountId) {

        return accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Transactional
    @Override
    public void deposit(Long accountId, BigDecimal amount) {
        Account account = accountRepository.findByIdForUpdate(accountId);

        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
    }

    @Transactional
    @Override
    public void withdraw(Long accountId, BigDecimal amount) {
        Account account = accountRepository.findByIdForUpdate(accountId);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
    }

    private String generateAccountNumber() {

        // Simple account number generation logic (for demonstration purposes)
        return "ACC" + System.currentTimeMillis()
                + new Random().nextInt(999);
    }
}
