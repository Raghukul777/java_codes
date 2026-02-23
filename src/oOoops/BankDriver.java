package oOoops;

public class BankDriver {

	public static void main(String[] args) {
		
		Bank b1 = new ICICI();
		System.out.println(b1.rateOfIntrest());
		
		Bank b2 =  new SBI();
		System.out.println(b2.rateOfIntrest());
		
		Bank b3 = new Kotak();
		System.out.println(b3.rateOfIntrest());
		

	}
	


}
