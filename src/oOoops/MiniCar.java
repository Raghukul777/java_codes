package oOoops;

public class MiniCar extends Ola {
	
	double price;

	public MiniCar(String staringPoint, String destinationPoint, double price) {
		super(staringPoint, destinationPoint);
		this.price = price;
	}
	public void miniCarRideDiscription() {
		System.out.println("Starting point: " + staringPoint);
		System.out.println("Destination point:" + destinationPoint);
		System.out.println("Cost per KM: " + price);
	}
	
	
	

}
