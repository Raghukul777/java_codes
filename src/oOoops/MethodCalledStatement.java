package oOoops;

public class MethodCalledStatement {

	public static void main(String[] args) {
		//add(10, 20);
		
		add(30,40);
		
		System.out.println(add(10,20));
		

	}
	public static double add(double a, double b) {
		
		double c = a + b;
		return c;
	}

}
