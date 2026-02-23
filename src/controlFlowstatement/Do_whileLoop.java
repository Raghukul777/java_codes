package controlFlowstatement;

public class Do_whileLoop {

	public static void main(String[] args) {
		int i =1;
		int sum = 0;
		do {
			sum +=i;
			i++;
		}while(i<=100);
    System.out.println("Sum of 1 to 100:"+ sum);
	}

}
