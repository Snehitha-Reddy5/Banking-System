package com.bankingmanagement.banking_system.dto;

import java.math.BigDecimal;

public class AccountRequestDTO {

    private String accountHolder;
    private BigDecimal balance;

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
