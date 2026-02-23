package ExceptionHandling;

public class AIOBException {

	public static void main(String[] args) {
		
		try {
			System.out.println("From try Block");
		   int a[]= new int[5];
		   a[10]=50;
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception go Handeled");
		}
		

	}

}
