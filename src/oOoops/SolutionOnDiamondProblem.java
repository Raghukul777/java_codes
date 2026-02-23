package oOoops;

public class SolutionOnDiamondProblem implements I1, I2{
	
	public void m1() {
		System.out.println("From m1() of interface I1");
	}

	public static void main(String[] args) {
		
		SolutionOnDiamondProblem dp = new SolutionOnDiamondProblem();
		dp.m1();

	}

}
