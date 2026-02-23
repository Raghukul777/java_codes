package oOoops;

public class Employee {
	
     String name;
     String empID;
     int age;
	public Employee(String name, String empID, int age) {
		super();
		this.name = name;
		this.empID = empID;
		this.age = age;
	}
     
	public void employeeDetails() {
		System.out.printf("Employee Name:" + name, "Employee ID:" + empID, "Employee Age:" + age);
	}

}
