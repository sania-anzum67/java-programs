package ConditionalStatements;


	import java.util.Scanner;

	public class Pythagoras {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter side a: ");
	        double a = sc.nextDouble();

	        System.out.print("Enter side b: ");
	        double b = sc.nextDouble();

	        System.out.print("Enter side c (hypotenuse): ");
	        double c = sc.nextDouble();

	        // Pythagoras theorem: a² + b² = c²
	        if (Math.pow(a, 2) + Math.pow(b, 2) == Math.pow(c, 2)) {
	            System.out.println("It follows the Pythagoras theorem.");
	        } else {
	            System.out.println("It does not follow the Pythagoras theorem.");
	        }

	        sc.close();
	    }
	}


