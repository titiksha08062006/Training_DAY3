package MethodoverLoding;

public class EmployeeDetails {
	 String name;
	 int empId; 
	long  mob;
	 String Address;
	 long adharNo;
	 int salary;
	public EmployeeDetails(String name,int empId,long mob,String Address,long adhar,int salary) {
		// TODO Auto-generated constructor stub
		this.name=name;
		this.empId=empId;
		this.mob=mob;
		this.Address=Address;
		this.adharNo=adharNo;
		this.salary=salary;
	}
	void displayResult() {
		System.out.println("Name:"+ name);
		System.out.println("Employee ID :"+ empId);
		System.out.println("Mobile number:"+ mob);
		System.out.println("Address "+Address);
		System.out.println("Adhar Number "+adharNo);
		System.out.println("Salary: "+salary);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  EmployeeDetails E1 = new EmployeeDetails( "Riya", 7890, 2679865267L, "Sector-11 Kharghar",782567109625L , 400000 );
		  E1.displayResult();
		  EmployeeDetails E2 = new EmployeeDetails( "Neha", 7390, 93794654586L, "Sector-14 Kharghar", 4566527740753L, 500000 );
		  E2.displayResult();
		  }

}
