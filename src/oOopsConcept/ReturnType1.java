package oOopsConcept;

public class ReturnType1 {

	public static void main(String[] args) {
		add (10,20);

	}
	public static int add(int a, float b) {
		System.out.println("From add (int a, float b)");
		return 40;
	}
	
	public static void add ( int a, char b) {
		System.out.println("From add (int a, char b)");
		
	}

}
