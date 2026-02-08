package com.assignment;
import java.util.Scanner;
public class IncrementDecrement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp;

        temp = n;
        System.out.println("++n = " + (++temp));

        temp = n;
        System.out.println("n++ = " + (temp++));

        temp = n;
        System.out.println("--n = " + (--temp));

        temp = n;
        System.out.println("n-- = " + (temp--));

        sc.close();
    }

	}


