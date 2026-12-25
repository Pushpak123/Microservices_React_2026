package com.example.demo.controller;

import com.example.demo.dto.AccountDto;
import com.example.demo.service.AccountService;
import lombok.AllArgsConstructor;
import org.aspectj.weaver.ResolvedPointcutDefinition;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private AccountService accountService;

    @PostMapping()
    public ResponseEntity<AccountDto>createAccount(@RequestBody AccountDto accountDto)
    {
        AccountDto savedAccount=accountService.createAccount(accountDto);
        return new ResponseEntity<>(savedAccount, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto>getAccountById(@PathVariable("id")Long accountId)
    {
        AccountDto accountDto=accountService.getAccountById(accountId);
        return ResponseEntity.ok(accountDto);
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto>deposit(@PathVariable("id")Long accountId,
                                             @RequestBody Map<String,Double>request)
    {
       Double amount =request.get("amount");
      AccountDto accountDto = accountService.deposit(accountId,amount);
      return ResponseEntity.ok(accountDto);

    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto>withdraw(@PathVariable("id")Long accountId,@RequestBody Map<String,Double>request)
    {
        Double amount =request.get("amount");
        AccountDto accountDto=accountService.withdraw(accountId,amount);
        return ResponseEntity.ok(accountDto);
    }
    @GetMapping()
    public ResponseEntity<List<AccountDto>>getAllAccounts()
    {
        List<AccountDto>accountDto=accountService.getAllAccounts();
        return ResponseEntity.ok(accountDto);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String>deleteAccount(@PathVariable("id")Long accountId)
    {
        accountService.deleteAccount(accountId);
        return ResponseEntity.ok("Account deleted successfully");
    }
}
