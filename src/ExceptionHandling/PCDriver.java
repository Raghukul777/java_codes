package ExceptionHandling;

public class PCDriver {

	

	public static void main(String[] args) {
		try {
			System.out.println("From try Block");
			Parent p1 = new Parent();
			Child ch = (Child) p1;
			System.out.println(ch.a);
			System.out.println(ch.b);
			System.out.println(ch.c);
			System.out.println(ch.d);
			
		}catch (ClassCastException e) {
			System.out.println("From the Handling");
			
		}


	}

}
