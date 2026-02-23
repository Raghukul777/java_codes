package controlFlowstatement;

import java.util.Scanner;

public class MatrimonialSite {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age :");
		
		int age = sc.nextInt();
		
		if(age>=18 && age<=30) {
			System.out.println("you go perfect match");
			
		}
		else if (age>=31 && age<=45) {
			System.out.println("Hard!!....But you have still hope...:)");
			
		}
		else if (age>=46) {
			System.out.println("Better luck for next life...At this time you must have government job...");
		}
		else if (age>=18 && age<=45) {
			System.out.println("first grow then come");
		}
	

	}

}
