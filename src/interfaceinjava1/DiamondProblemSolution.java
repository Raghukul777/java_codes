package interfaceinjava1;

public  class DiamondProblemSolution implements I1,I2 {
	public void m1() {
		System.out.println("From M1() of interface I1");
	}
	public void m2() {
		System.out.println("from m1() of Interface I2");
	}

	public static void main(String[] args) {
		DiamondProblemSolution d1= new Diamondproblemsolution();
		d1.m1();
		

	}
	
}
