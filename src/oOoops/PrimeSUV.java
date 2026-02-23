package oOoops;

public class PrimeSUV extends Ola {
	
	double price;

	public PrimeSUV(String staringPoint, String destinationPoint, double price) {
		super(staringPoint, destinationPoint);
		this.price = price;
	}
	public void primeSUVRideDiscription() {
		
		System.out.println("Starting point: " + staringPoint);
		System.out.println("Destination point:" + destinationPoint);
		System.out.println("Cost per KM: " + price);
	}

}
