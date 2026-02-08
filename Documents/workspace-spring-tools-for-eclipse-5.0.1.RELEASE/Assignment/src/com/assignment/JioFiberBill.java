package com.assignment;

public class JioFiberBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Question 7
		double cost =699;
		double gst=18;
        double gstamount=cost*gst/100;
        double finalcost=cost+gstamount;
        System.out.println("cost =" + cost);
        System.out.println("gstamount =" + gstamount);
        System.out.println("Final cost =" + finalcost);
	}

}
