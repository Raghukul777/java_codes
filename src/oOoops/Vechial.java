package oOoops;

public class Vechial {
	String colour;
	String speed;
	public Vechial(String colour, String speed) {
		super();
		this.colour = colour;
		this.speed = speed;
	}
	
	public String getColour() {
		return colour;
	}
	public String getSpeed() {
		return speed;
	}

	public void startEngine() {
		System.out.println("Engine started......");
	}
	public void Accelerate() {
		System.out.println("Accelerating>>>>");
	}
}
