package Conversions;

import java.util.Scanner;

public class temperatureConversion {
		public static void main(String [] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter your temperature:");
			double temp = sc.nextDouble();
			double fah = (temp*9/5)+32;
			System.out.println(fah);
		}

}
