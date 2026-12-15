package Encapsulation;

public class additioneg {

	public additioneg() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int sum=0;
   Arithematic obj =new Arithematic(30,40);
   sum =obj.additioneg(10,20);
   System.out.println("Addition of two number is="+sum);
	}

}
class Arithematic{
	int multiply=1;
	Arithematic(){
		System.out.println("Inside deault constructor!");
		
	}
	Arithematic(int x, int y){
		System.out.println("Inside parameter constructor (Addition= "+(x+y)+")");
		
	}
	int additioneg(int a,int b) {
		return a+b;
	}
}
