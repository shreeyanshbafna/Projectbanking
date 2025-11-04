package com.bank.customeraccsvc.controller;


import com.bank.customeraccsvc.entity.Account;
import com.bank.customeraccsvc.service.AccountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

@WebMvcTest(AccountController.class)
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AccountService accountService;

    @Test
    void testGetAccountByAccountNumber() throws Exception {
        Account acc = new Account();
        acc.setAccountNumber("ACC2001");
        acc.setBalance(1000.0);

        Mockito.when(accountService.getAccountByAccountNumber("ACC2001")).thenReturn(acc);

        mockMvc.perform(get("/accounts/accountNumber/ACC2001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value("ACC2001"))
                .andExpect(jsonPath("$.balance").value(1000.0));
    }

    @Test
    void testUpdateBalance() throws Exception {
        Account updated = new Account();
        updated.setAccountNumber("ACC2001");
        updated.setBalance(5000.0);

        Mockito.when(accountService.updateBalance(eq("ACC2001"), eq(5000.0))).thenReturn(updated);

        mockMvc.perform(put("/accounts/ACC2001/balance/5000.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(5000.0));
    }

    @Test
    void testGetAllAccounts() throws Exception {
        Account acc1 = new Account("ACC2001", 1000.0);
        Account acc2 = new Account("ACC2002", 2000.0);

        Mockito.when(accountService.getAllAccounts()).thenReturn(List.of(acc1, acc2));

        mockMvc.perform(get("/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
