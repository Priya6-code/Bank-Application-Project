package com.demo.bank.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.bank.entity.Account;
import com.demo.bank.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountrepository;
    private TransactionService transactionservice;

    public AccountServiceImpl(AccountRepository accountrepository, TransactionService transactionService) {
        this.accountrepository = accountrepository;
        this.transactionservice = transactionService;
    }

    @Override
    public Account createAccount(Account account) {
        return accountrepository.save(account);
    }

    @Override
    public Account getAccountById(Long id) {
        return accountrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountrepository.findAll();
    }

    @Override
    public void deleteAccountById(Long id) {
        accountrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        accountrepository.deleteById(id);
    }

    @Override
    public Account updateAccount(Long id, Account updatedAccount) {
        Account account = accountrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));

        double oldBalance = account.getBalance();
        double newBalance = updatedAccount.getBalance();

        account.setAccountholdername(updatedAccount.getAccountholdername());
        account.setBalance(newBalance);

        Account savedAccount = accountrepository.save(account);

        if (oldBalance != newBalance) {
            transactionservice.saveTransaction(id, id, Math.abs(newBalance - oldBalance), "UPDATE");
        }

        return savedAccount;
    }

    @Override
    public String deposit(Long accountId, double amount) {
        Account account = getAccountById(accountId);

        account.setBalance(account.getBalance() + amount);
        accountrepository.save(account);

        transactionservice.saveTransaction(null, accountId, amount, "CREDIT");

        return "Deposit successful";
    }

    @Override
    public String withdraw(Long accountId, double amount) {
        Account account = getAccountById(accountId);

        if (account.getBalance() < amount) return "Insufficient balance";

        account.setBalance(account.getBalance() - amount);
        accountrepository.save(account);

        transactionservice.saveTransaction(accountId, null, amount, "DEBIT");

        return "Withdrawal successful";
    }

    @Override
    public String transfer(Long fromAccountId, Long toAccountId, double amount) {
        Account sender = getAccountById(fromAccountId);
        Account receiver = getAccountById(toAccountId);

        if (sender.getBalance() < amount) return "Insufficient balance";

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountrepository.save(sender);
        accountrepository.save(receiver);

        transactionservice.saveTransaction(fromAccountId, toAccountId, amount, "TRANSFER");

        return "Transfer successful.";
    }
    
    @Override
    public String checkBalance(Long accountId) {
        Account account = getAccountById(accountId);
        return "Available balance: " + account.getBalance();
    }


}
