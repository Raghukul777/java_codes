package oOoops;

public class NIkhil extends Zomato {
	
	double payment;

	 NIkhil(String selectFood, String selectDestination, String orderedFood, String placedOrder, double payment) {
		super(selectFood, selectDestination, orderedFood, placedOrder);
		this.payment = payment;
	}
	 
	public void paymentRecipt() {
		System.out.println("Select food : " + selectFood);
		System.out.println("Select Destination:" + selectDestination);
		System.out.println("Ordered Food Status:" + orderedFood);
		System.out.println("Placed Order:" + placedOrder);
		System.out.println(" Total payment:" + payment);
		}
   
}
