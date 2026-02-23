package arrayProograms;

public class NumberDiviisibleBy3 {

	public static void main(String[] args) {
		int [] arr = {90,48,38,5,7,2,10,42,39,78,43};
		int count = 0;
		for(int i =0; i<arr.length;i++) {
			if (arr[i]%3==0) {
				count++;
			}
		}
		System.out.println("Number divisible by three :" + count);
		

	}

}
