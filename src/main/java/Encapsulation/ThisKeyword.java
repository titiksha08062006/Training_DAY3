package Encapsulation;

public class ThisKeyword {

	public ThisKeyword() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo obj =new Demo(10,30);
		obj.display();

	}

}
class Demo{
	int a=30;
	int b=40;
	Demo(int a, int b){
		this.a=a;
		this.b=b;
	}
	void display() {
		System.out.println("Value of a  is  "+a+""+"   value of b is"+b+ " Addition of a and b ="+(a+b));
	}
}
