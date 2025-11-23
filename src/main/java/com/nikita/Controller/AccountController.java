package com.nikita.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nikita.Entity.Account;
import com.nikita.service.AccountService;

@RestController
public class AccountController 
{
	
	@Autowired
	AccountService service;
	
	
	@PostMapping("/create")
	public ResponseEntity<Account> createAccount(@RequestBody Account account)
	{
		
		Account createAccount=service.createAccount(account);
		return ResponseEntity.status(HttpStatus.CREATED).build();

	}
	
	@GetMapping("/account/{accountNumber}")
	public ResponseEntity<Account> getAccountByAccountHolder(@PathVariable Long accountNumber) {
	    Account account = service.getAccountDetailsByAccountNumber(accountNumber);
	    return ResponseEntity.ok(account);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Account>> getAllAccounts() {
	    List<Account> accounts = service.getAllAccountDetails();
	    return ResponseEntity.ok(accounts);
	}
	
	@PostMapping("/deposit")
	public ResponseEntity<Account> depositAmount(
	        @RequestParam Long accountNumber,
	        @RequestParam Double amount) {

	    Account account = service.depositAmount(accountNumber, amount);
	    return ResponseEntity.ok(account);
	}

	@PostMapping("/withdraw")
	public ResponseEntity<Account> withdrawAmount(
	        @RequestParam Long accountNumber,
	        @RequestParam Double amount) {

	    Account updated = service.withdrawAmount(accountNumber, amount);
	    return ResponseEntity.ok(updated);
	}
	
	@DeleteMapping("/close/{accountNumber}")
	public ResponseEntity<String> closeAccount(@PathVariable Long accountNumber) {

	    service.closeAccount(accountNumber);

	    return ResponseEntity.ok("Account closed successfully");
	}

}
