class Account1 {
    private double balance;
    private String accountNumber; 

    
    public void setBalance(double balance) {
        if (balance > 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance updating!! (negative Balance)");
        }
    }

    
    public double getBalance() {
        return this.balance;
    }

    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    
    public String getAccountNumber() {
        return this.accountNumber;
    }

    
    public void withdraw(double amount) {
    if (amount <= 0) {
        System.out.println("Withdrawal amount must be positive.");
    } else if (amount > balance) {
        System.out.println("Insufficient balance.");
    }
  }

    
   public void deposit(double amount) {
	   if (amount <= 0) {
        System.out.println("Deposit amount must be positive.");
    } else {
        System.out.println(amount + " deposited successfully.");
	}
   }
}