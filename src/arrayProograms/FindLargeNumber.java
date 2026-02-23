package arrayProograms;

public class FindLargeNumber {

	public static void main(String[] args) {
		int [] arr = {90,48,38,5,7,2,10,42,39,78,43};
		int res = arr[0];
		for (int i = 0 ; i<arr.length;i++) {
			if(arr [i]>res) {
				res= arr[i];
			}
					}

	
	System.out.println(res);
	}
}
