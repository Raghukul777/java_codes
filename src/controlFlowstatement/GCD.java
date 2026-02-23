package controlFlowstatement;

public class GCD {

	public static void main(String[] args) {
		int a = 56;
		int b = 98;
		do {
			if(a>b) {
				a = a-b;
			}else {
				b = b-a;
			}
		}while(a!=b);
		System.out.println("GCD : " + a);

	}

}
