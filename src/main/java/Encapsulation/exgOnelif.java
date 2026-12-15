// Is user elligible for voting or not 
package Encapsulation;

import java.util.Scanner;

public class exgOnelif {

	public exgOnelif() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            System.out.println("Enter the age of voter:");
              Scanner sc = new Scanner(System.in);
               int age = sc.nextInt();
              if ( age < 18) {
            	  System.out.println(age+ "The voter age is below 18 not elligible");
              }
              else if(age>=18) {
            	  System.out.println(age+"The voter age is above 18 is elligible");
              }
	}

}