package com.assignment;

public class PizzaBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double PizzaCost=399.0;
		int qty=2;
		double discount=20;
		
		double TwoPizzaCost=PizzaCost*qty;
		double discountAmount=TwoPizzaCost*discount/100;
		double Finalbill=TwoPizzaCost-discountAmount;
		
		System.out.println("Total = " + TwoPizzaCost );
        System.out.println("Discount = " + discountAmount);
		System.out.println("Finalbill "+ Finalbill);

	}

}
