package com.bank.customeraccsvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.customeraccsvc.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}