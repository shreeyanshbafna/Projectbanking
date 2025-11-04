package com.bank.customeraccsvc.service;


import com.bank.customeraccsvc.entity.Account;
import com.bank.customeraccsvc.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testUpdateBalance() {
        Account acc = new Account("ACC2001", 1000.0);
        when(accountRepository.findByAccountNumber("ACC2001")).thenReturn(Optional.of(acc));

        Account updated = accountService.updateBalance("ACC2001", 2000.0);

        assertEquals(2000.0, updated.getBalance());
        verify(accountRepository).save(acc);
    }
}
