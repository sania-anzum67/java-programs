package BillCalculating;

import java.util.Scanner;

public class BillCalculating {
	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your total bill:");
		double total = sc.nextDouble();
		System.out.println("enter your total person:");
		int per= sc.nextInt();
		double bill = total/per;
		 System.out.println("amount should be paid per person:"); 
		System.out.println(bill);
        double rem = total%per;
        System.out.println("remaining amount is:"); 
        System.out.println(rem);
		
	}
}
