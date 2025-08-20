package MaxMinAverage;
import java.util.Scanner;

public class MaxMinAverage {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter three numbers: ");
	        double n1 = sc.nextDouble();
	        double n2 = sc.nextDouble();
	        double n3 = sc.nextDouble();

	        double max = Math.max(n1, Math.max(n2, n3));
	        double min = Math.min(n1, Math.min(n2, n3));
	        double avg = (n1 + n2 + n3) / 3;

	        System.out.println("Maximum: " + max);
	        System.out.println("Minimum: " + min);
	        System.out.println("Average: " + avg);

	        sc.close();
	    }
	}


