package ExceptionHandling;

public class NullPointerExpection {

	public static void main(String[] args) {
		
		try {
			System.out.println("from try block");
			String S = null;
			System.out.println(S.toLowerCase());
			System.out.println(S);
			System.out.println(S.toUpperCase());
			System.out.println(S);

		}catch(NullPointerException e) {
			System.out.println("Expection got handling");
			
		}
		
		
		
		
	}

}
