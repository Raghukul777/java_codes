package oOoops;

public class ReturnType {

	public static void main(String[] args) {
		
		System.out.println("From Main");
		ram();
		System.out.println("End Of Main");
		

	}

	private static void ram() {
		System.out.println("From Ram.......Hi sheela");
		System.out.println("cheppu/tell me");
		System.out.println("yes I will give you but you have do some work for me");
		int res = sheela(1000);
		
		
		
	}
	public static int sheela(int money) {
		
		System.out.println("Hello Ram...");
		System.out.println("Ram I Want Your Help");
		System.out.println("I need some money");
		System.out.println("Yess I dot it");
		System.out.println("Sheela Start Executing");
		System.out.println("but at time executing she will do some mistake");
		return 500;
		
	}

}
