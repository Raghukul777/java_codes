package variableDatatypeOperators;

public class BitwiseOperator {

	public static void main(String[] args) {
		
		int a = 5;//0101
		int b = 3;//0011
		int and = a & b;//0001 -> 1
		int or = a | b;//0111 -> 7
		int xor = a ^ b;//0110 -> 6
		int not = ~a;//
		int sl = a << 2;
		int sr = a >> 2;
		
		
		System.out.println(and);
		System.out.println(or);
		System.out.println(xor);
		System.out.println(not);
		System.out.println(sl);
		System.out.println(sr);
		System.out.println(a);
		System.out.println(b);
		
		
		

	}

}
