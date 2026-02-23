package controlFlowstatement;

public class LargerDigit {

	public static void main(String[] args) {
		int num = 67434854;
		int large = 0;
		do {
			int digi = num % 10;
			if (digi < large) {
				large = digi;
			}
			num /= 10;
		}while(num < 0);
        System.out.println(" number :" + large);
	}

}
