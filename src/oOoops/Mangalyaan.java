package oOoops;

public class Mangalyaan extends Spacecraft {
	
	String destination;
	String payload;
	public Mangalyaan(String destination, String payload) {
		super();
		this.destination = destination;
		this.payload = payload;
	}
	public String getDestination() {
		return destination;
	}

	public String getpayload() {
		return payload;
	}
	public void land() {
		System.out.println("Mangalyan landed successfully on mars");
	}
	public void collectdata() {
		System.out.println("Mangalyan started collecting data from mars");
	}
	
	
	

}
