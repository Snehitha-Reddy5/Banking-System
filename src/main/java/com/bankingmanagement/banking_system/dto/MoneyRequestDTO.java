package com.bankingmanagement.banking_system.dto;

import java.math.BigDecimal;

public class MoneyRequestDTO {

    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
