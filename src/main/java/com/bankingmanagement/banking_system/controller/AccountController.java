package com.bankingmanagement.banking_system.controller;
import java.util.List;
import com.bankingmanagement.banking_system.entity.Account;
import com.bankingmanagement.banking_system.service.AccountService;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.bankingmanagement.banking_system.entity.BankTransaction;
import com.bankingmanagement.banking_system.service.BankTransactionService;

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
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }

    @PutMapping("/{id}")
    public Account updateAccount(
            @PathVariable Long id,
            @RequestBody Account account) {

        return accountService.updateAccount(id, account);
    }
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {

        accountService.deleteAccount(id);

        return "Account deleted successfully!";
    }

    @PostMapping("/{id}/deposit")
    public Account depositMoney(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> request) {

        BigDecimal amount = request.get("amount");

        return accountService.depositMoney(id, amount);
    }

    @PostMapping("/{id}/withdraw")
    public Account withdrawMoney(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> request) {

        BigDecimal amount = request.get("amount");

        return accountService.withdrawMoney(id, amount);
    }

    @PostMapping("/transfer")
    public String transferMoney(@RequestBody Map<String, Object> request) {

        Long senderId = Long.valueOf(request.get("senderId").toString());
        Long receiverId = Long.valueOf(request.get("receiverId").toString());
        BigDecimal amount = new BigDecimal(request.get("amount").toString());

        accountService.transferMoney(senderId, receiverId, amount);

        return "Money transferred successfully";
    }
    @GetMapping("/{id}/transactions/sent")
    public List<BankTransaction> getSentTransactions(@PathVariable Long id) {
        return transactionService.getSentTransactions(id);
    }

    @GetMapping("/{id}/transactions/received")
    public List<BankTransaction> getReceivedTransactions(@PathVariable Long id) {
        return transactionService.getReceivedTransactions(id);
    }

    @GetMapping("/{id}/transactions")
    public List<BankTransaction> getAllTransactions(@PathVariable Long id) {
        return transactionService.getAllTransactions(id);
    }
}
