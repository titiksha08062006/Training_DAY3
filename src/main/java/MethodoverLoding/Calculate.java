package MethodoverLoding;

public class Calculate {
	int a,b;
	
		public Calculate(int a,int b) {
		// TODO Auto-generated constructor stub
			this .a=a;
			this .b=b; 
	}
        int Add(int a, int b) {
        	return a+b;
        }
        int Sub(int a, int b) {
        	return a-b;
        }
        int Multiplication(int a, int b) {
        	return a*b;
        }
        int Division(int a, int b) {
        	return a/b;
        }
        void displayresult() {
        	System.out.println("Addition="+Add(a,b));
        	System.out.println("Substraction="+Sub(a,b));
        	System.out.println("Multiplication="+Multiplication(a,b));
        	System.out.println("Division="+Division(a,b));
        }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculate C1 = new Calculate(100,50);
		C1.displayresult();
		Calculate C2 = new Calculate(10,2);
		C2.displayresult();
	}

}
