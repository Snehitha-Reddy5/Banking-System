package com.bankingmanagement.banking_system.service;
import java.util.List;
import java.math.BigDecimal;
import com.bankingmanagement.banking_system.entity.Account;
import com.bankingmanagement.banking_system.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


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
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public Account updateAccount(Long id, Account updatedAccount) {

        Account existingAccount = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        existingAccount.setAccountHolder(updatedAccount.getAccountHolder());
        existingAccount.setBalance(updatedAccount.getBalance());

        return accountRepository.save(existingAccount);
    }

    public void deleteAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        accountRepository.delete(account);
    }

    public Account depositMoney(Long id, BigDecimal amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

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

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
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

        Account sender = accountRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account receiver = accountRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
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