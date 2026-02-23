package controlFlowstatement;

public class Palindrome {

	public static void main(String[] args) {
		int num = 1234321;
		int oN = num;
		int res = 0;
		
		do {
			res = res *10 + num % 10;
			num /= 10;
		}while(num > 0);
		if(oN == res) {
			System.out.println(oN  +  "is palindrome Number");
		}else {
			System.out.println(oN + "is not palindrome Number");
		}

	}

}
