package com.bankingmanagement.banking_system.dto;

import java.math.BigDecimal;

public class AccountResponseDTO {

    private Long id;
    private String accountHolder;
    private BigDecimal balance;

    public AccountResponseDTO(Long id, String accountHolder, BigDecimal balance) {
        this.id = id;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
