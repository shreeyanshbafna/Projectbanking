package com.bank.transactionsvc.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transactions {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String accountNumber;
	private double amount;
	private String type; // DEPOSIT / WITHDRAW
	private double balanceAfterTxn;

	private LocalDateTime timestamp;

	public Transactions() {
	}

	public Transactions(String accountNumber, double amount, String type, double balanceAfterTxn) {
		this.accountNumber = accountNumber;
		this.amount = amount;
		this.type = type;
		this.balanceAfterTxn = balanceAfterTxn;
		this.timestamp = LocalDateTime.now();
	}

	// getters and setters
	public Long getId() {
		return id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getBalanceAfterTxn() {
		return balanceAfterTxn;
	}

	public void setBalanceAfterTxn(double balanceAfterTxn) {
		this.balanceAfterTxn = balanceAfterTxn;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
}