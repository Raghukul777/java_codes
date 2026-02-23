package ExceptionHandling;

import java.rmi.AccessException;

public class ArithemeticExpression {

	public static void main(String[] args) throws AccessException {
		
		
		System.out.println("From try Block");
		int a = 5/0;
		System.out.println(a);
		
		

	}

}
