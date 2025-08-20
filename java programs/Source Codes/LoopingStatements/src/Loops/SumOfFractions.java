package Loops;

import java.util.Scanner;

public class SumOfFractions {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the limit");
		int n1= sc.nextInt();
		double s=0.0;
			for(int i=2;i<=n1;i=i+2) {
					s=s+(1.0/i);
					System.out.println("1/ " +i);
					
				}
			System.out.println(s);
			}
		}


