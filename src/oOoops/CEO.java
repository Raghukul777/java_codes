package oOoops;

public class CEO extends Manager {
	
	String ceoID;

	public CEO(String name, String empID, int age, String manId, String dept, String ceoID) {
		super(name, empID, age, manId, dept);
		this.ceoID = ceoID;
	}
	
	public void ceoDetails() {
		employeeDetails();
		System.out.println("CEO ID: " + ceoID);
	}


}
