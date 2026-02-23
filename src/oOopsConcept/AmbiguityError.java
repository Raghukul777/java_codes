package oOopsConcept;

public class AmbiguityError {

	public static void main(String[] args) {
		add(5,10);
	}
	public static void add(float a, int b) {
		System.out.println("From add(int a, int b)");
	}
	public static void add (int a, float b) {
		System.out.println("from add (int a, float b");
	}
	public static void add (int a, double b) {
		System.out.println("from add (int a, double b");
	}

}
