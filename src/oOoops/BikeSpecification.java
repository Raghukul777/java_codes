package oOoops;

public class BikeSpecification extends Bike {
	int engineCC;
	String fuelType;
	
	public BikeSpecification(String colour, String speed, String gearType, String breakType, int engineCC,
			String fuelType) {
		
		super(colour, speed, gearType, breakType);
		this.engineCC = engineCC;
		this.fuelType = fuelType;
	}
	public int getEngineCC(){
		return engineCC;
	}
	public String getFuelType() {
		return fuelType;
	}
	public void bikeDetails() {
		System.out.println("bike details");
		System.out.println("Engine CC:" + engineCC);
		System.out.println("Fuel type:" + fuelType);
	}

	

	

}
