package com.bank.transactionsvc.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.transactionsvc.entity.Transactions;
import com.bank.transactionsvc.service.TransactionsService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionsService transactionsService;

    @PostMapping("/deposit/{accountNumber}")
    public ResponseEntity<Transactions> deposit(
            @PathVariable String accountNumber,
            @RequestParam Double amount) {
        return ResponseEntity.ok(transactionsService.deposit(accountNumber, amount));
    }

    @PostMapping("/withdraw/{accountNumber}")
    public ResponseEntity<Transactions> withdraw(
            @PathVariable String accountNumber,
            @RequestParam Double amount) {
        return ResponseEntity.ok(transactionsService.withdraw(accountNumber, amount));
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<Transactions>> getTransactions(@PathVariable String accountNumber) {
        return ResponseEntity.ok(transactionsService.getTransactions(accountNumber));
    }
}