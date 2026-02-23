package ExceptionHandling;

public class NumberFormatException {

	public static void main(String[] args) {
		try {
			System.out.println("fromm try block");
			String S = "Nikhil";
			int i = Integer.parseInt(S);
		}catch (NumberFormatException e) {
			
		}
		

	}

}
