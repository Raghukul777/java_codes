package arrayProograms;

public class SecondLargestNumber {

	public static void main(String[] args) {
		int [] arr = {90,48,38,5,7,2,10,42,39,78,43};
		System.out.println("Second Largest number:" + FindSecondLargestNumber(arr));

	}
	public static int FindSecondLargestNumber(int[]num) {
		int LargeNum1 = Integer.MIN_VALUE;
		int LargeNum2 = Integer.MIN_VALUE;
		for (int number : num) {
			if(number>LargeNum1) {
				LargeNum2 = LargeNum1;
				LargeNum1 = number;
			}else if (number > LargeNum2 && number != LargeNum1) {
				LargeNum2 = number;
			}
		}
		return LargeNum2;
	}

}
