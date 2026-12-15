package MethodoverLoding;

public class Rectangle {
       double length;
       double  breath;
	public Rectangle() {
		// TODO Auto-generated constructor stub
		this(1.0,1.0);
	}
  Rectangle(double side){
	  this(side,side);
  }
  Rectangle(double length, double breath){
	  this.length= length ;
	  this. breath=breath;
  }
  double calculateArea() {
	  return length*breath;
  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Rectangle r1 = new Rectangle();
         Rectangle r2 =new Rectangle(5,6 );
         Rectangle r3 =new Rectangle(4,6 );
         System.out.println(r1.calculateArea());
         System.out.println(r2.calculateArea());
         System.out.println(r3.calculateArea());


	}

}
