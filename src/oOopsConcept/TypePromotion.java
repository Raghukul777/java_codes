package oOopsConcept;

public class TypePromotion {

	public static void main(String[] args) {
		add (10,20);
		
		
	}
	public static void add(int a, float b) {
		System.out.println("from add(int a, float b)");
	}
	
	public static void add (int a, char b) {
		System.out.println("from add(int a, int b)");
	}

}
