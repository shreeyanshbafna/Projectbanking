package com.bank.transactionsvc.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bank.transactionsvc.dto.AccountDTO;
import com.bank.transactionsvc.entity.Transactions;
import com.bank.transactionsvc.repository.TransactionRepository;

@Service
public class TransactionsService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private RestTemplate restTemplate;

    // ✅ Use service name registered in Eureka
    private static final String ACCOUNT_SVC_URL = "http://customeraccsvc/accounts/";

    public Transactions deposit(String accountNumber, Double amount) {
        return updateBalance(accountNumber, amount, "DEPOSIT");
    }

    public Transactions withdraw(String accountNumber, Double amount) {
        return updateBalance(accountNumber, -amount, "WITHDRAW");
    }

    public List<Transactions> getTransactions(String accountNumber) {
        return transactionRepository.findByAccountNumber(accountNumber);
    }

    private Transactions updateBalance(String accountNumber, Double amount, String type) {
        // 1️⃣ Fetch account details by account number
        ResponseEntity<AccountDTO> response = restTemplate.getForEntity(
                ACCOUNT_SVC_URL + "accountNumber/" + accountNumber,
                AccountDTO.class
        );

        AccountDTO account = response.getBody();
        if (account == null) {
            throw new RuntimeException("Account not found: " + accountNumber);
        }

        double newBalance = account.getBalance() + amount;

        if (newBalance < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        // 2️⃣ Update account balance via REST call
        restTemplate.put(ACCOUNT_SVC_URL + accountNumber + "/balance/" + newBalance, null);

        // 3️⃣ Save transaction record
        Transactions transactions = new Transactions();
        transactions.setAccountNumber(accountNumber);
        transactions.setType(type);
        transactions.setAmount(amount);
        transactions.setBalanceAfterTxn(newBalance);
        transactions.setTimestamp(LocalDateTime.now());

        return transactionRepository.save(transactions);
    }
}