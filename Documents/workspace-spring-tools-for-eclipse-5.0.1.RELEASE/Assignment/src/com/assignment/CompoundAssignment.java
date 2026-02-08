package com.assignment;
import java.util.Scanner;
public class CompoundAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        System.out.println("Original x = " + x);

        x += 5;
        System.out.println("After += 5, x = " + x);

        x *= 2;
        System.out.println("After *= 2, x = " + x);

        x /= 3;
        System.out.println("After /= 3, x = " + x);

        x %= 2;
        System.out.println("After %= 2, x = " + x);

        sc.close();
    }



}
