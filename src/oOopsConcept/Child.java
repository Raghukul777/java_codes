package oOopsConcept;

public class Child extends Parent {

	public static void main(String[] args) {
		
			
		}
		public void m1() {
			System.out.println("From child class M1()");
		

	}
	public static  void main1(String[] args) {
		Parent p1 = new Parent ();
		p1.m1();
		Child ch1 = new Child();
		ch1.m1();
		Parent p2 = ch1;
		p2.m1();
		Child ch2 = (Child)p2;//
		ch2.m1();
		
	}

}
