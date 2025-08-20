package Loops;

import java.util.Scanner;

public class PrintEvenNumYouWant {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter how many even numbers you want");
		int n= sc.nextInt();
		if(n>=0) {
			int i=0;
		for(int a=0;a<=n;a++) {
			System.out.println(i);
			i =i+2;
		}
			}
		else {
			System.out.println("only postive numbers allowed");
		}
		}
	}




