package controlFlowstatement;

import java.util.Scanner;


public class NumberDivisibleBy7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your starting number:");
		int start = sc.nextInt();
		System.out.println("Enter your ending number:");
		int end = sc.nextInt();
		int count = 0;
		
		for (int i = start; i<=end;i++) {
			if (i % 7 == 0) {
				count ++;
				System.out.println("Number is divisible by 7" + i);
			}
		}
		System.out.println("Total number which are divisible by seven"  +  count);
		

	}

}
