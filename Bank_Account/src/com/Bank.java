package com;

import java.util.HashMap;
import java.util.Map;

public class Bank {
	private Map<String, Account> accounts;

	// for store the multiple accounts details 
    public Bank() {
        accounts = new HashMap<>();
    }
    // for creating banking account 
    public void createAccount(String accountNumber, String accountHolder, double initialBalance) {
        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account number already exists!");
            return;
        }
        // save that details to HashMap
        accounts.put(accountNumber, new Account(accountNumber, accountHolder, initialBalance));
        System.out.println("Account created successfully for " + accountHolder);
    }
    // get the account details from the a/c Number
    public Account getAccount(String accountNumber) {
    	if(accounts.containsKey(accountNumber)) 
        return accounts.get(accountNumber);
    	else
		return null;
    }
    // for deposit the amount to corresponding a/c
    public void deposit(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
        	if(amount>0) {
            acc.deposit(amount);
        	System.out.println(amount+" Credited || A/C Balance : "+acc.getBalance());
        	}else
        		System.out.println("Enter Valid Amount");
        } else {
            System.out.println("Account not found!");
        }
    }
// for withdraw the fund 
    public void withdraw(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
        	if(amount>0) {
        		if(acc.withdraw(amount))
            	System.out.println(amount+" Debited || A/C Balance : "+acc.getBalance());
            }else
            	System.out.println("Enter Positive Amount");
           
        } else {
            System.out.println("Account not found!");
        }
    }
// for transfer fund from one a/c to another a/c
    public void transfer(String fromAccNo, String toAccNo, double amount) {
        Account fromAcc = accounts.get(fromAccNo);
        Account toAcc = accounts.get(toAccNo);

        if (fromAcc == null || toAcc == null) {
            System.out.println("One or both accounts not found!");
            return;
        }

        if (fromAcc.withdraw(amount)) {
            toAcc.deposit(amount);
            System.out.println("Transferred " + amount + " from " + fromAccNo + " to " + toAccNo);
        }
    }

    
}
