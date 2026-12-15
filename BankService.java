package bank.service;

import bank.model.BankAccount;

public class BankService {
	
	public void deposit(BankAccount account , double amount) {
		if(amount >=0) {
		
			double balance = account.getBalance();
		
			balance = balance + amount;   // deposit 
			
			account.setBalance(balance);
	
		System.out.println(" Balance after deposit: "  + balance  );
	}
		else { 
			System.out.println("Not valid amount");
		}
			
		}
	public void withdraw (BankAccount  account , double amount) {
	
		double balance = account.getBalance();
		
		if(amount>=0 && amount<=balance ) {
			balance = balance - amount;
			
			account.setBalance(balance);
	
		//	System.out.println("amount withdrawed  =  + amount ");  
		
			displayAccount(account); 
		
			
		
	}
		else { 
			System.out.println("Balance not sufficient ");
		}
		
}
	public void displayAccount(BankAccount account) {
		
	System.out.println(account.getAccountNumber() + " "  + account.getBalance() + account.getCustomerName() + " " + account.getAccountType());
	}

}
