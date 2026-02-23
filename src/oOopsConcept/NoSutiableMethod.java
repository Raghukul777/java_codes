package oOopsConcept;

public class NoSutiableMethod {

	public static void main(String[] args) {
		
		add(12,34.45);
	
	}
	public static void add(int a,float b) {
		System.out.println("from add(int a,int b)");
	}
	public static void add(int a,int b) {
		System.out.println("from add(int a,int b)");
	}

}
