package oOoops;

public class GenaralManager extends Employee {
	
	String gmID;

	public GenaralManager(String name, String empID, int age, String gmID) {
		super(name, empID, age);
		this.gmID = gmID;
	}
	
	public void generalManagerDetails() {
		employeeDetails();
		System.out.println("General Manager Id:" + gmID);
	}

}
