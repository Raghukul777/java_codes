package oOoops;

public class Account {
      private String acc_hol_name;
      private int acc_no;
      private double balance;
	public Account(String acc_hol_name, int acc_no, double balance) {
		super();
		this.acc_hol_name = acc_hol_name;
		this.acc_no = acc_no;
		this.balance = balance;
	}
      
      public String getName() {
    	  return acc_hol_name;
      }
      public void setName(String newName, int old_acc_no) {
    	  if(this.acc_no == old_acc_no){
    		  this.acc_hol_name = newName;
    		  System.out.println("account name update successfully");
    		  
    	  }else {
    		  System.out.println("Invalid account number");
    		  
    	  }
      }
      



public int getAccNo() {
	return acc_no;
}
public double getBalance() {
	return balance;
}
public void setBalance(double newBal,int old_acc_no) {
	if(this.acc_no == old_acc_no) {
		this.balance += newBal;
		System.out.println("ammount is credited in account successfully");
	}else {
		System.out.println("Invalid account Number");
		
	}
	
}
public void withdrawl(double newAmt,int old_acc_no) {
	if(this.acc_no == old_acc_no) {
		this.balance -= newAmt;
		System.out.println("Amount debited Successfully");
	}else {
		System.out.println("invalid account number");
	}
	public void getBankDetails() {
		System.out.println("Account Holder Name: "+acc_hol_name);
		System.out.println("account number:"+acc_no);
		System.out.println("account balance"+balance);
	}
	
}
