package oOopsConcept;

public class MethodOverloading2 {

	public static void main(String[] args) {
		
		add(12.45, 69.96);
		add(10, 12.25);
		add(10, 20);
		
		
	}
	public static void add(double a, double b) {
		System.out.println("from add(double a, double b)");
	}
	public static void add(int a, double b) {
		System.out.println("from add (int a, double b)");
	}
	public static void add(int a, int b) {
		System.out.println("from add (int a, int b)");
	}

}
