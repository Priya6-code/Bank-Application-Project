package com.demo.bank.service;

import java.util.List;

import com.demo.bank.entity.Transaction;

public interface TransactionService {

	 void saveTransaction(Long fromAccountId, Long toAccountId, double amount,String type);

	 List<Transaction> getTransactions(Long accountId);

	
}
