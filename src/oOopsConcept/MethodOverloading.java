package oOopsConcept;

public class MethodOverloading {

	public static void main(String[] args) {
		
		add(10);
		add(10,20);
		add(10,20,30);
		
		

	}
	public static void add(int a) {
		System.out.println("from add (int a)");
	}
	
	public static void add(int a, int b) {
		System.out.println("From add int a, int b)");
	}
	public static void add(int a, int b, int c) {
		System.out.println("from add(int a, int b, int c)");
	}
	

}
