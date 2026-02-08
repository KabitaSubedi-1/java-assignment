package com.assignment;
import java.util.Scanner;

public class ArithmeticOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
 System.out.println("Enter first number (a) :");
 int a=sc.nextInt();
 System.out.println("Enter second number (b ):");
 int b=sc.nextInt();
 
 int addition = a+b;
 int subtraction = a-b;
 int multiplication = a*b;
 double division =a/b;
 int modulus=a%b;
  
 System.out.println("addition : "+ addition);
 System.out.println("Subtraction: " + subtraction);
 System.out.println("Multiplication: " + multiplication);
 System.out.println("Division: " + division);
 System.out.println("Modulus: " + modulus);

 sc.close();
}
}
	


