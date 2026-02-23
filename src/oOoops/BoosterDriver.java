package oOoops;

public class BoosterDriver {

	public static void main(String[] args) {
		
		Mangalyaan mang = new Mangalyaan ("Mangalyaan","5 November 2013","Mars","Rover");
		
		System.out.println(mang.getMissionName());
		mang.lanuch();
		mang.Orbit();
		
		System.out.println(mang.getDestination());
		mang.land();
		mang.collectData();

	}

}
