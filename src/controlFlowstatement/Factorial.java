package controlFlowstatement;
import java.util.Scanner;
public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your number:");
		int num = sc.nextInt();
		
		int fact = 1;
		int i = num;
		do {
			fact *= i;
			i--;
		}while(i>0);
		System.out.println("Factorial:" + fact);

	}

}
