package com;

import java.util.Scanner;

public class BankApp {
	static String accNumber;
	static String accName;
    static double amount;

	public static void main(String[] args) {
		   Scanner scanner = new Scanner(System.in);
		   Bank bank=new Bank();;
		   int choice = 0;
		 // Menu for the Banking Operation
        while (true) {
            System.out.println("\nBank Menu:");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Fund");
            System.out.println("3. Withdraw Fund");
            System.out.println("4. Transaction History");
            System.out.println("5. Transfer Fund");
            System.out.println("6. Exit");

            System.out.print("Choose an option: ");
            try {
            	 choice = scanner.nextInt();
            }catch(Exception e) {
            	System.out.println("Enter Valid Input");
            }
            
            scanner.nextLine(); // Consume leftover newline

            switch (choice) {
                case 1: 
                	System.out.print("Enter Unique Account Number: ");
                	accNumber=scanner.nextLine();
                	System.out.print("Enter Account Holder Name: ");
                	accName=scanner.nextLine();
                	System.out.print("Enter the Initial deposit Amount : ");
                	amount =scanner.nextDouble();
                	bank.createAccount(accNumber, accName, amount);
                    break;
                case 2:
                	System.out.print("Enter Account Number: ");
                	accNumber=scanner.nextLine();
                	System.out.print("Enter the Amount to deposit : ");
                	amount =scanner.nextDouble();
                	bank.deposit(accNumber, amount);
                    break;
                case 3:
                	System.out.print("Enter Account Number: ");
                	accNumber=scanner.nextLine();
                	System.out.print("Enter the Amount to deposit : ");
                	amount =scanner.nextDouble();
                	bank.withdraw(accNumber, amount);
                    break;
                case 4:
                	System.out.println("Enter the Account Number");
                	accNumber=scanner.nextLine();
                	try {
                	bank.getAccount(accNumber).printTransactionHistory();
                	}catch(NullPointerException ex) { 
                	System.out.println("Account Number Not Exit !! Try Again..");
                	}
                    break;
                case 5:
                	System.out.println("Enter the From Account Number");
                	String accNumberFrom=scanner.nextLine();
                	System.out.println("Enter the To Account Number");
                	String accNumberTo=scanner.nextLine();
                	System.out.println("Enter the Amount");
                	amount=scanner.nextDouble();
                	bank.transfer(accNumberFrom, accNumberTo, amount);
                	break;
              case 6:
                    System.out.println("Exiting Bank App.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    
	}

}
