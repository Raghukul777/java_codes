package oOoops;

public class OlaDriver {

	public static void main(String[] args, Auto a1) {
		
		Auto al = new Auto("Nikhil","Parul University",13);
		MiniCar mc = new MiniCar ("Mokshith","vadodara Railway Station",20);
		PrimeSUV ps = new PrimeSUV ("varun","hosipital road",25);
		
		al.autoRideDiscription();
		mc.miniCarRideDiscription();
		ps.primeSUVRideDiscription();

	}

}
