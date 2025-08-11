package com;

import java.util.ArrayList;
import java.util.List;

public class Account {
	private String accountNumber;
    private String accountHolder;
    private double balance;
    private List<String> transactions;
    
    // constructor for store the details and create a arraylist for save the transaction
    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with initial balance: " + initialBalance);
    }
    
    public String getAccountHolder() {
		return accountHolder;
	}
    public String getAccountNumber() {
		return accountNumber;
	}
    

	public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }
        balance += amount;
        transactions.add("Deposited: " + amount + " | Balance: " + balance);
    }
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return true;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds!");
            return false;
        }
        balance -= amount;
        transactions.add("Withdrew: " + amount + " | Balance: " + balance);
        return true;
    }
    public double getBalance() {
        return balance;
    }
    public void printTransactionHistory() {
        System.out.println("Transaction History for " + accountHolder + ":");
        try{
        	for (String t : transactions) {
            System.out.println(t);
        }
        }catch(Exception ex) {
        	System.out.println("Transaction is Null");
        	
        }
    }
}
