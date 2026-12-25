package com.example.demo.service.impl;

import com.example.demo.dto.AccountDto;
import com.example.demo.entity.Account;
import com.example.demo.mapper.AccountMapper;
import com.example.demo.repository.AccountRepository;
import com.example.demo.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account= AccountMapper.mapToAccount(accountDto);
        Account savedAccount=accountRepository.save(account);
        AccountDto savedAccountDto=AccountMapper.mapToAccountDto(savedAccount);
        return savedAccountDto;
    }

    @Override
    public AccountDto getAccountById(Long accountId) {
        Account account=accountRepository.findById(accountId)
                .orElseThrow(()->new RuntimeException("account not exists"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposit(Long accountId, double amount) {
        Account account=accountRepository.findById(accountId)
                .orElseThrow(()->new RuntimeException("account not exists"));
        double total=account.getBalance() + amount;
        account.setBalance(total);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);

    }

    @Override
    public AccountDto withdraw(Long accountId, double amount) {
        Account account=accountRepository.findById(accountId)
                .orElseThrow(()->new RuntimeException("account not exists"));
        if(account.getBalance()<amount)
        {
            throw new RuntimeException("Insufficient account");
        }
        double total=account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);

    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account>accounts=accountRepository.findAll();
        return accounts.stream().map((account)->
                AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long accountId) {
        Account account=accountRepository.findById(accountId)
                .orElseThrow(()->new RuntimeException("account not exists"));
        accountRepository.deleteById(accountId);

    }
}
