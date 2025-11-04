package com.bank.customeraccsvc.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.customeraccsvc.entity.Account;
import com.bank.customeraccsvc.entity.Customer;

public interface AccountRepository extends JpaRepository<Account, Long> {
	 List<Account> findByCustomerCustomerId(Long customerId);


	    Optional<Account> findByAccountNumber(String accountNumber);
}