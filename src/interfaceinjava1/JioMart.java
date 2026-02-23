package interfaceinjava1;

public class JioMart extends EcommerceAapp {
	
	public void Makepayment (double amt) {
		System.out.println("Making payment in INR:" + amt +" Through JioMart paylater");
	}
	
	public void displayProdcuts() {
		System.out.println("displaying product on jio mart");
	}
	public void searchProdcuts (String productName) {
		System.out.println("Searching for product:" + productName + "On Jio mart");
	}
	public void login(String userName, String password) {
		System.out.println("Logging inn to Jio mart account with UserName"  + userName +" ");
		
	}
	public void logout() {
		System.out.println("Logging Out of Jio mart Account");
	}

	public static void main(String[] args) {
		JioMart jm = new JioMart();
		jm.login("Nikhil","1234567");
		jm.searchProdcuts("Mobile : Samsung");
		jm.displayProdcuts();
		jm.logout();
		
		
	}

}
