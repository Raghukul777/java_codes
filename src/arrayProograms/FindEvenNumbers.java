package arrayProograms;

public class FindEvenNumbers {

	public static void main(String[] args) {
		int arr[]= { 20,7,86,45,34,98,29,28,9,6,3,8,0};
		for (int i = 0; i<arr.length;i++) {
			if ( arr[i]%2==0) {
				System.out.println(arr[i]);
			}
		}

	}

}
