package Loops;

import java.util.Scanner;

public class EvenNumUsingWhile {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number for printing zero to where you want:");
		int n= sc.nextInt();
		if(n>0) {
			int i=0;
		while(i<=n) {
			if(i%2==0) {
			System.out.println(i);
			i=i+2;
		}
		}
		}
	}
	}

