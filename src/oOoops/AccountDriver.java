package oOoops;

public class AccountDriver {

	public static void main(String[] args) {
		
		Account acl = new Account("Nikhil",230303124,100000);
        System.out.println(acl.getName());
        acl.setName("varun",230303124);
        System.out.println(acl.getName());
        
        System.out.println(acl.getAccNo());
        System.out.println(acl.getBalance());
        
        acl.setBalance(30000, 230303124);
        System.out.println(acl.getBalance());
        
        acl.withdrawl(10000,230303124);
        System.out.println(acl.getBalance());
        
        
        
	}

}
