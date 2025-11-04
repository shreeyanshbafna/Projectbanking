package com.bank.customeraccsvc.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.customeraccsvc.entity.Account;
import com.bank.customeraccsvc.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")

public class AccountController {

    private final AccountService accountService;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    @PostMapping("/customer/{customerId}")
    public ResponseEntity<Account> createAccount(@PathVariable Long customerId, @Valid @RequestBody Account account) {
        return ResponseEntity.ok(accountService.createAccount(customerId, account));
    }
    @GetMapping("/accountNumber/{accountNumber}")
    public ResponseEntity<Account> getAccountByAccountNumber(@PathVariable String accountNumber) {
        return ResponseEntity.ok(
            accountService.getAccountByAccountNumber(accountNumber)
        );
    }
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Account>> getAccounts(@PathVariable Long customerId) {
        return ResponseEntity.ok(accountService.getAccountsByCustomer(customerId));
    }

    @PutMapping("/{accountNumber}/balance/{newBalance}")
    public ResponseEntity<Account> updateBalance(
            @PathVariable String accountNumber,
            @PathVariable Double newBalance) {
        Account updatedAccount = accountService.updateBalance(accountNumber, newBalance);
        return ResponseEntity.ok(updatedAccount);
    }

}
