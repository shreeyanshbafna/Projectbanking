package com.bank.transactionsvc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.transactionsvc.entity.Transactions;

public interface TransactionRepository extends JpaRepository<Transactions, Long>  {

	List<Transactions> findByAccountNumber(String accountNumber);

}
