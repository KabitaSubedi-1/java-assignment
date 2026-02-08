package com.assignment;
import java.util.Scanner;
public class LogicalOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        boolean x = (a > 0);   // condition 1
        boolean y = (b > 0);   // condition 2

        System.out.println("x && y = " + (x && y));
        System.out.println("x || y = " + (x || y));
        System.out.println("!x     = " + (!x));
        System.out.println("!y     = " + (!y));

        sc.close();
    }


	}


