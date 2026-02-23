package variableDatatypeOperators;

import java.util.Scanner;

public class ArithmeticOperator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your 1st Number:");
		int num1 = sc.nextInt();
		System.out.println("Enter your 2nd Number:");
		int num2 = sc.nextInt();
		
		//Addition
		int sum = num1 + num2;
		System.out.println("Addition = " + sum);
		
		//Subtraction
		
		int diff = num1 - num2;
		System.out.println("Subtraction = " + diff);
		
		//Multiplication
		
		int prod = num1 * num2;
		System.out.println("Multiplication =" + prod);
		
		// Division
		
		if (num2 != 0) {
			int div = num1 / num2;
			System.out.println("Divsion = " + div);
			
		}else {
			System.out.println("Cannot divide by Zero");
		}
		
		//Modulus
		
		if (num2 != 0) {
			int mod = num1 % num2;
			System.out.println("Modulus = " + mod);
		}else {
			System.out.println("Cannot divide by Zero");
		}
		
		
		
		
		

	}

}
