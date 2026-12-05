package com.bankingmanagement.banking_system.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponseDTO {

    private Long id;
    private String type;
    private BigDecimal amount;
    private Long sourceAccountId;
    private String sourceAccountHolder;
    private Long destinationAccountId;
    private String destinationAccountHolder;
    private LocalDateTime createdAt;

    public TransactionResponseDTO(
            Long id,
            String type,
            BigDecimal amount,
            Long sourceAccountId,
            String sourceAccountHolder,
            Long destinationAccountId,
            String destinationAccountHolder,
            LocalDateTime createdAt) {

        this.id = id;
        this.type = type;
        this.amount = amount;
        this.sourceAccountId = sourceAccountId;
        this.sourceAccountHolder = sourceAccountHolder;
        this.destinationAccountId = destinationAccountId;
        this.destinationAccountHolder = destinationAccountHolder;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Long getSourceAccountId() {
        return sourceAccountId;
    }

    public String getSourceAccountHolder() {
        return sourceAccountHolder;
    }

    public Long getDestinationAccountId() {
        return destinationAccountId;
    }

    public String getDestinationAccountHolder() {
        return destinationAccountHolder;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
