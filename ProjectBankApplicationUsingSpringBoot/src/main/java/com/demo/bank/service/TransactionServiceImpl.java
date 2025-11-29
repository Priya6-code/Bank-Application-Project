package com.demo.bank.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.bank.entity.Transaction;
import com.demo.bank.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionrepository;

    public TransactionServiceImpl(TransactionRepository transactionrepository) {
        this.transactionrepository = transactionrepository;
    }

    @Override
    public void saveTransaction(Long fromAccountId, Long toAccountId, double amount, String type) {

        Transaction transaction = new Transaction();
        transaction.setSenderAccountId(fromAccountId);
        transaction.setReceiverAccountId(toAccountId);
        transaction.setAmount(amount);
        transaction.setType(type);   // Use the passed type value
        transaction.setStatus("SUCCESS");

        transactionrepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactions(Long accountId) {
        return transactionrepository.findBySenderAccountIdOrReceiverAccountId(accountId, accountId);
    }
}
