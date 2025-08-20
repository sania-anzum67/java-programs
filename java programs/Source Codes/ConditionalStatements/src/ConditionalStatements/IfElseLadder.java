package ConditionalStatements;
import java.util.Scanner;


public class IfElseLadder {
	
			public static void main(String [] args) {
				Scanner sc = new Scanner (System.in);
				System.out.println("enter your temp num:");
				int temp=sc.nextInt();
				if(temp>=50) {
					System.out.println("hot");
				}
				else if(temp>=15) {
					System.out.println("cold");
				}
				else if(temp>=30) {
					System.out.println("humid");
				}
				else if(temp<=15) {
					System.out.println("freezing");
				}
				else {
					System.out.println("not defined");
				}
					
				}
	}

