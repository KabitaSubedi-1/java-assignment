package com.assignment;
import java.util.Scanner;
public class MixofOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a: ");
	        int a = sc.nextInt();

	        System.out.print("Enter b: ");
	        int b = sc.nextInt();

	        System.out.print("Enter c: ");
	        int c = sc.nextInt();

	        boolean result = (a + b > c) && (b != 0);

	        System.out.println("Result: " + result);

	        sc.close();
	    }
	
	}


