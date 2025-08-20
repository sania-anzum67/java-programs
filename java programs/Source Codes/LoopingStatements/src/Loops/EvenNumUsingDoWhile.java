package Loops;

import java.util.Scanner;

public class EvenNumUsingDoWhile {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter number of even integers");
		int n=sc.nextInt();
		int i=0;
		if(n>=0) {
			
		}
		do {
				System.out.println(i);
				i =i+2;
		}
		while(i<=n);

}

}
