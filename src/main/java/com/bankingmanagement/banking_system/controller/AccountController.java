package com.bankingmanagement.banking_system.controller;
import java.util.List;
import com.bankingmanagement.banking_system.entity.Account;
import com.bankingmanagement.banking_system.service.AccountService;
import org.springframework.web.bind.annotation.*;
import com.bankingmanagement.banking_system.entity.BankTransaction;
import com.bankingmanagement.banking_system.service.BankTransactionService;
import com.bankingmanagement.banking_system.dto.AccountRequestDTO;
import com.bankingmanagement.banking_system.dto.AccountResponseDTO;
import com.bankingmanagement.banking_system.dto.TransferRequestDTO;
import com.bankingmanagement.banking_system.dto.AccountUpdateRequestDTO;
import com.bankingmanagement.banking_system.dto.MoneyRequestDTO;
import com.bankingmanagement.banking_system.dto.TransactionResponseDTO;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;
    private final BankTransactionService transactionService;

    public AccountController(
            AccountService accountService,
            BankTransactionService transactionService) {

        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    @PostMapping
    public AccountResponseDTO createAccount(
            @RequestBody AccountRequestDTO request) {

        Account account = new Account();

        account.setAccountHolder(request.getAccountHolder());
        account.setBalance(request.getBalance());

        Account savedAccount = accountService.createAccount(account);

        return new AccountResponseDTO(
                savedAccount.getId(),
                savedAccount.getAccountHolder(),
                savedAccount.getBalance()
        );
    }

    @GetMapping
    public List<AccountResponseDTO> getAllAccounts() {

        List<Account> accounts = accountService.getAllAccounts();

        return accounts.stream()
                .map(account -> new AccountResponseDTO(
                        account.getId(),
                        account.getAccountHolder(),
                        account.getBalance()
                ))
                .toList();
    }

    @GetMapping("/{id}")
    public AccountResponseDTO getAccountById(@PathVariable Long id) {

        Account account = accountService.getAccountById(id);

        return new AccountResponseDTO(
                account.getId(),
                account.getAccountHolder(),
                account.getBalance()
        );
    }

    @PutMapping("/{id}")
    public AccountResponseDTO updateAccount(
            @PathVariable Long id,
            @RequestBody AccountUpdateRequestDTO request) {

        Account updatedAccount = new Account();
        updatedAccount.setAccountHolder(request.getAccountHolder());

        Account savedAccount = accountService.updateAccount(id, updatedAccount);

        return new AccountResponseDTO(
                savedAccount.getId(),
                savedAccount.getAccountHolder(),
                savedAccount.getBalance()
        );
    }
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {

        accountService.deleteAccount(id);

        return "Account deleted successfully!";
    }

    @PostMapping("/{id}/deposit")
    public AccountResponseDTO depositMoney(
            @PathVariable Long id,
            @RequestBody MoneyRequestDTO request) {

        Account account = accountService.depositMoney(
                id,
                request.getAmount()
        );

        return new AccountResponseDTO(
                account.getId(),
                account.getAccountHolder(),
                account.getBalance()
        );
    }

    @PostMapping("/{id}/withdraw")
    public AccountResponseDTO withdrawMoney(
            @PathVariable Long id,
            @RequestBody MoneyRequestDTO request) {

        Account account = accountService.withdrawMoney(
                id,
                request.getAmount()
        );

        return new AccountResponseDTO(
                account.getId(),
                account.getAccountHolder(),
                account.getBalance()
        );
    }

    @PostMapping("/transfer")
    public String transferMoney(@RequestBody TransferRequestDTO request) {

        accountService.transferMoney(
                request.getSenderId(),
                request.getReceiverId(),
                request.getAmount()
        );

        return "Transfer successful";
    }
    @GetMapping("/{id}/transactions/sent")
    public List<TransactionResponseDTO> getSentTransactions(
            @PathVariable Long id) {

        return transactionService.getSentTransactions(id)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @GetMapping("/{id}/transactions/received")
    public List<TransactionResponseDTO> getReceivedTransactions(
            @PathVariable Long id) {

        return transactionService.getReceivedTransactions(id)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @GetMapping("/{id}/transactions")
    public List<TransactionResponseDTO> getAllTransactions(
            @PathVariable Long id) {

        return transactionService.getAllTransactions(id)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
    private TransactionResponseDTO convertToDTO(BankTransaction transaction) {

        return new TransactionResponseDTO(
                transaction.getId(),
                transaction.getType(),
                transaction.getAmount(),

                transaction.getSourceAccount() != null
                        ? transaction.getSourceAccount().getId()
                        : null,

                transaction.getSourceAccount() != null
                        ? transaction.getSourceAccount().getAccountHolder()
                        : null,

                transaction.getDestinationAccount() != null
                        ? transaction.getDestinationAccount().getId()
                        : null,

                transaction.getDestinationAccount() != null
                        ? transaction.getDestinationAccount().getAccountHolder()
                        : null,

                transaction.getCreatedAt()
        );
    }
}
