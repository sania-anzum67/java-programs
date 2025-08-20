package ConditionalStatements;


	import java.util.Scanner;

	public class TriangleCheck {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Taking input for three sides
	        System.out.print("Enter side 1: ");
	        double side1 = sc.nextDouble();

	        System.out.print("Enter side 2: ");
	        double side2 = sc.nextDouble();

	        System.out.print("Enter side 3: ");
	        double side3 = sc.nextDouble();

	        // Check using Triangle Inequality Theorem
	        if (side1 + side2 > side3 && 
	            side1 + side3 > side2 && 
	            side2 + side3 > side1) {
	            System.out.println("The given sides can form a triangle.");
	        } else {
	            System.out.println("The given sides cannot form a triangle.");
	        }

	        sc.close();
	    }
	}


