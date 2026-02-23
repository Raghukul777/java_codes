package stringclass;

public class StringManipulation {

	public static void main(String[] args) {
		
		String s1 = new String("Hello");
		String s2 = new String("Hello");
		String s3 = "Hello";
		String s4 = "Hello";
		String s5 = s1;
		String s6 = s5;
		
		System.out.println(s1 == s2);//false
		System.out.println(s1.equals(s2));//true
		System.out.println(s3 == s4);//true
		System.out.println(s3.equals(s4));//true
		System.out.println(s5 == s6);//true
		System.out.println(s5.equals(s6));//true
	}

}
