package com.bankingmanagement.banking_system.service;
import java.util.List;
import java.math.BigDecimal;
import com.bankingmanagement.banking_system.entity.Account;
import com.bankingmanagement.banking_system.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.bankingmanagement.banking_system.exception.AccountNotFoundException;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final BankTransactionService transactionService;

    public AccountService(
            AccountRepository accountRepository,
            BankTransactionService transactionService) {

        this.accountRepository = accountRepository;
        this.transactionService = transactionService;
    }
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found with ID: " + id));
    }

    public Account updateAccount(Long id, Account updatedAccount) {

        Account existingAccount = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with ID: " + id
                        ));

        existingAccount.setAccountHolder(updatedAccount.getAccountHolder());

        return accountRepository.save(existingAccount);
    }

    public void deleteAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + id));

        accountRepository.delete(account);
    }

    public Account depositMoney(Long id, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero"
            );
        }

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + id));

        account.setBalance(account.getBalance().add(amount));

        Account savedAccount = accountRepository.save(account);

        transactionService.recordTransaction(
                "DEPOSIT",
                amount,
                null,
                savedAccount
        );

        return savedAccount;
    }

    public Account withdrawMoney(Long id, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero"
            );
        }

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + id));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        Account savedAccount = accountRepository.save(account);

        transactionService.recordTransaction(
                "WITHDRAWAL",
                amount,
                savedAccount,
                null
        );

        return savedAccount;
    }

    @Transactional
    public void transferMoney(Long senderId, Long receiverId, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be greater than zero"
            );
        }

        if (senderId.equals(receiverId)) {
            throw new IllegalArgumentException(
                    "Sender and receiver cannot be the same account"
            );
        }

        Account sender = accountRepository.findById(senderId)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with ID: " + senderId
                        ));

        Account receiver = accountRepository.findById(receiverId)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with ID: " + receiverId
                        ));

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        transactionService.recordTransaction(
                "TRANSFER",
                amount,
                sender,
                receiver
        );
    }
}