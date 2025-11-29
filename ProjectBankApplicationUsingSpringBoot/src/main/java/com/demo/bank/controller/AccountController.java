package com.demo.bank.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.bank.entity.Account;
import com.demo.bank.entity.Transaction;
import com.demo.bank.service.AccountService;
import com.demo.bank.service.TransactionService;

@RestController 
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountservice;
    
    private TransactionService transactionservice;

    public AccountController(AccountService accountservice,TransactionService transactionservice) {
        this.accountservice = accountservice;
        this.transactionservice=transactionservice;
    }

    @PostMapping("/addAccount")
    public ResponseEntity<Account> addAccount(@RequestBody Account account) {
        return new ResponseEntity<>(accountservice.createAccount(account), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long id) {
        return ResponseEntity.ok(accountservice.getAccountById(id));
    }
    
    @GetMapping("/getAllAccounts")
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountservice.getAllAccounts());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
    	accountservice.deleteAccountById(id);
    	return ResponseEntity.ok("Account deleted successfully");
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(@PathVariable Long id, @RequestBody Account updatedAccount) {
        return ResponseEntity.ok(accountservice.updateAccount(id, updatedAccount));
    }

    @GetMapping("/transactions/{accountId}")
    public ResponseEntity<List<Transaction>> getTransactionHistory(@PathVariable Long accountId) {
        return ResponseEntity.ok(transactionservice.getTransactions(accountId));
    }
    
    @GetMapping("/{id}/balance")
    public ResponseEntity<String> checkBalance(@PathVariable Long id) {
        return ResponseEntity.ok(accountservice.checkBalance(id));
    }

    
    @PostMapping("/{id}/deposit")
    public String deposit(@PathVariable Long id, @RequestParam double amount) {

        Account account = accountservice.getAccountById(id);
        account.setBalance(account.getBalance() + amount);
        accountservice.updateAccount(id, account);

        transactionservice.saveTransaction(id, id, amount, "DEPOSIT");

        return "Deposit successful";
    }

    @PostMapping("/{id}/withdraw")
    public String withdraw(@PathVariable Long id, @RequestParam double amount) {

        Account account = accountservice.getAccountById(id);

        if(account.getBalance() < amount){
            return "Insufficient balance";
        }

        account.setBalance(account.getBalance() - amount);
        accountservice.updateAccount(id, account);

        transactionservice.saveTransaction(id, id, amount, "WITHDRAW");

        return "Withdrawal successful";
    }

    @PostMapping("/{senderId}/transfer/{receiverId}")
    public String transfer(@PathVariable Long senderId,
                           @PathVariable Long receiverId,
                           @RequestParam double amount) {

        Account sender = accountservice.getAccountById(senderId);
        Account receiver = accountservice.getAccountById(receiverId);

        if(sender.getBalance() < amount){
            return "Insufficient balance";
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountservice.updateAccount(senderId, sender);
        accountservice.updateAccount(receiverId, receiver);

        transactionservice.saveTransaction(senderId, receiverId, amount, "TRANSFER");

        return "Transfer successful";
    }


}
