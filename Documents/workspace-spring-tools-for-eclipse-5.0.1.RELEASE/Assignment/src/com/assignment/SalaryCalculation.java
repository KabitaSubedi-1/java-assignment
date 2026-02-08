package com.assignment;

public class SalaryCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double basic = 85000;

        double ta = basic * 15 / 100;
        double da = basic * 20 / 100;
        double hra = basic * 18 / 100;

        double pf = basic * 20 / 100;
        double tax = basic * 25 / 100;

        double gross = basic + ta + da + hra;
        double net = gross - (pf + tax);

        System.out.println("Gross Salary = " + gross);
        System.out.println("Net Salary = " + net);
    }


	}


