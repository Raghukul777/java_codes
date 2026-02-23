package oOoops;

public class Bike extends Vechial {
	String gearType;
	String breakType;
	public Bike(String colour, String speed, String gearType, String breakType) {
		super(colour, speed);
		this.gearType = gearType;
		this.breakType = breakType;
	}
	public String getGeartype() {
		return gearType;
	}
	public String getBreakType() {
		return breakType;
	}
	
	public void gearShift() {
		System.out.println("Gear shifted....");
	}

	
	

}
