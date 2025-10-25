class CustomerRunner{
 public static void main(String[]args){
	 Account1 ac= new Account1();
	  
	  
	  ac.setBalance(-1000);
	  System.out.println("Balance:"+ac.getBalance());
	  

       ac.setAccountNumber("1234567890");
       System.out.println("Account Number: " + ac.getAccountNumber());

       
        ac.setBalance(5000);
        System.out.println("Balance after valid update: " + ac.getBalance());

      
        ac.deposit(1500);
        System.out.println("Balance after deposit: " + ac.getBalance());

       
        ac.withdraw(2000);
        System.out.println("Balance after withdrawal: " + ac.getBalance());

        
        ac.withdraw(10000);
        System.out.println("Balance after invalid withdrawal: " + ac.getBalance());
 }
}