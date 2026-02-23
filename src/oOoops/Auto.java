package oOoops;

public class Auto extends Ola {
	
	double price;

	public Auto(String staringPoint, String destinationPoint, double price) {
		super(staringPoint, destinationPoint);
		this.price = price;
	}
	
	public void autoRideDiscription() {
		System.out.println("Starting point: " + staringPoint);
		System.out.println("Destination point:" + destinationPoint);
		System.out.println("Cost per KM: " + price);
	}
	
	

}
