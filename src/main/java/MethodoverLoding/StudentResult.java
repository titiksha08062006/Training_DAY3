package MethodoverLoding;

public class StudentResult {
 String name;
 int rollNumber; 
 int [] marks;
	public StudentResult(String name, int rollNumber,int [] marks) {
		// TODO Auto-generated constructor stub
		this.name=name;
		this.rollNumber=rollNumber;
	}
int calculateTotal() {
	int total=0;
	for(int mark:marks) {
		total +=mark;
	}
	return total;
}
double calculateAverage() {
	return (double) calculateTotal()/marks.length;
}
void displayResult() {
	System.out.println("Name:"+ name);
	System.out.println("Roll no.:"+ rollNumber);
	System.out.println("Total:"+ calculateTotal());
	System.out.println("Total:"+ calculateAverage());
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] marks1 = {85, 90, 78, 92, 88};
	        StudentResult s1 = new StudentResult("Riya", 101, marks1);
	        s1.displayResult();

	        System.out.println("----------------");

	        int[] marks2 = {70, 65, 80, 75, 60};
	        StudentResult s2 = new StudentResult("Rohan", 102, marks2);
	        s2.displayResult();
	}

}
