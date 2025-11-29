package com.demo.bank.service;

import java.util.List;

import com.demo.bank.entity.Account;

public interface AccountService {
	
	  Account createAccount(Account account);
	  Account getAccountById(Long id);
	  List<Account> getAllAccounts();
	  void deleteAccountById(Long id);
	 
	  Account updateAccount(Long id,Account updatedAccount);
	   String deposit(Long accountId,double amount);
	   String withdraw(Long accountId,double amount);
	   String transfer(Long fromAccountId ,Long ToAccountId,double amount);
	   String checkBalance(Long accountId);


}
