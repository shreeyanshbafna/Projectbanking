package com.bank.customeraccsvc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.customeraccsvc.entity.Account;
import com.bank.customeraccsvc.exception.ResourceNotFoundException;
import com.bank.customeraccsvc.repository.AccountRepository;
import com.bank.customeraccsvc.repository.CustomerRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountService {

	private final AccountRepository accountRepository;
	private final CustomerRepository customerRepository;

	@Autowired
	public AccountService(AccountRepository accountRepository, CustomerRepository customerRepository) {
		this.accountRepository = accountRepository;
		this.customerRepository = customerRepository;
	}

	public Account createAccount(Long customerId, Account account) {
		var customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));

		account.setCustomer(customer);
		return accountRepository.save(account);
	}

	public List<Account> getAccountsByCustomer(Long customerId) {
		return accountRepository.findByCustomerCustomerId(customerId);
	}
	public Account getAccountByAccountNumber(String accountNumber) {
	    return accountRepository.findByAccountNumber(accountNumber)
	            .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));
	}

	@Transactional
	public Account updateBalance(String accountNumber, Double amount) {
		Account account = accountRepository.findByAccountNumber(accountNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));

		if (amount < 0) {
			throw new IllegalArgumentException("Balance cannot be negative");
		}

		account.setBalance(amount);
		return accountRepository.save(account);
	}
}