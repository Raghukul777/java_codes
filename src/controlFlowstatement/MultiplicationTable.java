package controlFlowstatement;
import java.util.Scanner;
public class MultiplicationTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your Number:");
		int num = sc.nextInt();
		if(num < 1 || num >100) {
			System.out.println("Invalid Input");
		}
		int i = 1;
		while(i <= num) {
			System.out.println("Table of" + i +":");
			int j = 1;
			while(j<=10) {
				System.out.println(i + "x"+ j + "=" + (i*j));
				j++;
			}
			System.out.println();
			i++;
		}

	}

}
