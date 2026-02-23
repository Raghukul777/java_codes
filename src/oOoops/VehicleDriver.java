package oOoops;

public class VehicleDriver {

	public static void main(String[] args) {
		
		
	    //Vehicle v = new Vehicle(); For Abstract class we cannot create the object
		Vehicle v1 = new Bike1 ();// upcasting
		v1.wheels();
		Vehicle v2 = new Car();//upcasting
		v2.wheels();
	

	}

}
