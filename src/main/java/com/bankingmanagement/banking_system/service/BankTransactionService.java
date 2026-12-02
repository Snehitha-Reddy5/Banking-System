package com.bankingmanagement.banking_system.service;

import com.bankingmanagement.banking_system.entity.Account;
import com.bankingmanagement.banking_system.entity.BankTransaction;
import com.bankingmanagement.banking_system.repository.BankTransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.math.BigDecimal;

@Service
public class BankTransactionService {

    private final BankTransactionRepository transactionRepository;

    public BankTransactionService(BankTransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void recordTransaction(
            String type,
            BigDecimal amount,
            Account source,
            Account destination) {

        BankTransaction transaction = new BankTransaction();

        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setSourceAccount(source);
        transaction.setDestinationAccount(destination);

        transactionRepository.save(transaction);
    }
    public List<BankTransaction> getSentTransactions(Long accountId) {
        return transactionRepository.findBySourceAccountId(accountId);
    }

    public List<BankTransaction> getReceivedTransactions(Long accountId) {
        return transactionRepository.findByDestinationAccountId(accountId);
    }
    public List<BankTransaction> getAllTransactions(Long accountId) {

        return transactionRepository
                .findBySourceAccount_IdOrDestinationAccount_IdOrderByCreatedAtDesc(
                        accountId,
                        accountId
                );
    }
}
