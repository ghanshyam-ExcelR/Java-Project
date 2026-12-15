package bank.model;

public class BankAccount {
	private long accountNumber;
	private String  customerName;
	private String accountType;
	private double balance;
	
	
	public BankAccount() {  
		System.out.println("Its default constructor");   //  Default  CONSTRUCTOR  
	}
	
		public BankAccount(long accountNumber, String customerName) {
			this.accountNumber = accountNumber;
		     this.customerName = customerName;
		   this.accountType = "Saving";
		     balance  = 0 ;
		}
		
		public BankAccount(long accountNumber,
				String customerName,
			    String accountType,
 				double balance) {
		
			this.accountNumber = accountNumber;
			this.customerName = customerName ;
			this.accountType = accountType;
			this.balance = balance; 
		}

		public long getAccountNumber() {
			return accountNumber;
		}

		
		public void setAccountNumber(long accountNumber) {
			this.accountNumber = accountNumber;
		}

		
		public String getCustomerName() {
			return customerName;
		}
		
		
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}

		
		public String getAccountType() {
			return accountType;
		}

		
		public void setAccountType(String accountType) {
			this.accountType = accountType;
		}

		
		public double getBalance() {
			return balance;
		}
		
		public void setBalance(double balance ) {
			this.balance = balance; 
			
		}
		
		public void displayAccountDetails() {  
		
			System.out.println(accountNumber + " " +  accountType + " " +  customerName + " " + balance  );
		}
		
		

       public void displayPublicMessage()  {
    	   System.out.println("in displayPublicMessage ");
       }
       
    	   protected void displayProtectedMessage() {
    		   System.out.println(" in displayProtectedMessage");
    	   }
    	   void  displayDefaultMessage() {
    		   System.out.println("in displayDefaultMessage ");
    	   }
       }
    	   
		
