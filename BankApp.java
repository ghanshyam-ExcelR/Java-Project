package bank.application;

import bank.model.BankAccount;


import bank.service.BankService;

public class BankApp {
	public static void main(String[] args) {
		
		BankAccount account = new BankAccount();
		
		BankAccount account2 = new BankAccount(1002, " Pravin ", "Saving", 100000);
		
		BankAccount account3 = new BankAccount(1003, " Ghanshyam ", " Current ", 50000);
	    
		BankService service = new BankService();
		service.displayAccount(account2);
		service.deposit(account2, 100000);
		service.displayAccount(account2);
		service.withdraw(account2, 50000);
	}
	

}
