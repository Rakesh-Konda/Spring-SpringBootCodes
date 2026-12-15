package com.rock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rock.Service.AccountService;
import com.rock.model.Account;

@RestController
public class AccountController {
	
	@Autowired
	AccountService accountService;

	@PostMapping("/add")
	public Account addAccount(@RequestBody Account account) {
		return accountService.addAccount(account);
	}
	
	@GetMapping("/get/{id}")
	public Account getAccount(@PathVariable long id) {
		return accountService.getAccount(id);
	}
	
	@PutMapping("/update/{id}")
	public Account updateAccount(@RequestBody Account account, @PathVariable long id) {
		return accountService.updateAccount( id, account);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteAccount(@PathVariable long id) {
		return accountService.deleteAccount(id);
	}
	
}
