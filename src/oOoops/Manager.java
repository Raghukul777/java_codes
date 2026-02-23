package oOoops;

public class Manager extends Employee {
	
	String manId;
	String dept;
	public Manager(String name, String empID, int age, String manId, String dept) {
		super(name, empID, age);
		this.manId = manId;
		this.dept = dept;
	}
	
	public void managerDetails() {
		employeeDetails();
		System.out.printf("Manager Id:" + manId, "Department:" + dept);
	}
	

}
