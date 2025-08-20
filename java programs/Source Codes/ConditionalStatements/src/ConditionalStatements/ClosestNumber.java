package ConditionalStatements;

	import java.util.Scanner;

	public class ClosestNumber {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Taking inputs
	        System.out.print("Enter first number: ");
	        int num1 = sc.nextInt();

	        System.out.print("Enter second number: ");
	        int num2 = sc.nextInt();

	        System.out.print("Enter target number: ");
	        int target = sc.nextInt();

	        // Calculate distances from target
	        int diff1 = Math.abs(num1 - target);
	        int diff2 = Math.abs(num2 - target);

	        // Compare differences
	        if (diff1 < diff2) {
	            System.out.println(num1 + " is closer to " + target);
	        } else if (diff2 < diff1) {
	            System.out.println(num2 + " is closer to " + target);
	        } else {
	            System.out.println("Both numbers are equally close to " + target);
	        }

	        sc.close();
	    }
	}


