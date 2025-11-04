package com.bank.customeraccsvc.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.customeraccsvc.entity.Customer;
import com.bank.customeraccsvc.exception.ResourceNotFoundException;
import com.bank.customeraccsvc.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public Customer addCustomer(Customer customer) {
    	  // If accounts are included, set the relationship manually
        if (customer.getAccounts() != null) {
            customer.getAccounts().forEach(acc -> acc.setCustomer(customer));
        }
        return customerRepository.save(customer);
    }

    public Customer getCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
