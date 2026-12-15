
//There are total 3 types of constructor 1.copy const 2. parameterised const 3. default const 
//In java there 2 types of constructor 1. default const 2. copy const
//OOP
package Encapsulation;

import java.util.Scanner;

public class egUsgSwitchCase {

	public egUsgSwitchCase() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the age of voter:");
        Scanner sc = new Scanner(System.in);
         int age = sc.nextInt();
          switch (age) {
         case 1:
             System.out.println("Elligible for voting " + (age>= 18));
             break;
         case 2:
        	 System.out.println("Not Elligible for voting !" + (age<18));
             break;
          }
	}

}
