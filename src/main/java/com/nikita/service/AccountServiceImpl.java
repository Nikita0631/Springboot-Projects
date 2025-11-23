package com.nikita.service;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nikita.Entity.Account;
import com.nikita.Repository.AccountRepository;
@Service
public class AccountServiceImpl implements AccountService
{
	@Autowired
	AccountRepository repo;

	@Override
	public Account createAccount(Account account) 
	{
		Account account_saved=repo.save(account);
		return account_saved;
	}

	@Override
	public Account getAccountDetailsByAccountNumber(Long accountNumber) {
	    return repo.findById(accountNumber)
	            .orElseThrow(() -> new RuntimeException("Account is not present"));
	}


	@Override
	public List<Account> getAllAccountDetails() {
	    return repo.findAll();
	}


	@Override
	public Account depositAmount(Long accountNumber, Double amount) {

	    Account account = repo.findById(accountNumber)
	            .orElseThrow(() -> new RuntimeException("Account not found"));

	    // Add amount
	    double updatedBalance = account.getAccount_balance() + amount;
	    account.setAccount_balance(updatedBalance);

	    return repo.save(account); // save updated balance
	}

	@Override
	public Account withdrawAmount(Long accountNumber, Double amount) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void closeAccount(Long accountNumber) {
		// TODO Auto-generated method stub
		
	}

}
