package com.bankingmanagement.banking_system.repository;

import com.bankingmanagement.banking_system.entity.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankTransactionRepository
        extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findBySourceAccountId(Long accountId);

    List<BankTransaction> findByDestinationAccountId(Long accountId);
    List<BankTransaction> findBySourceAccount_IdOrDestinationAccount_IdOrderByCreatedAtDesc(
            Long sourceAccountId,
            Long destinationAccountId
    );
}

