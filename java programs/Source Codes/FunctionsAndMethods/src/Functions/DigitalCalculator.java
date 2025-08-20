package Functions;


	import java.util.Scanner;

	public class DigitalCalculator {

	    // Functions for each operation
	    static int add(int a, int b) {
	        return a + b;
	    }

	    static int subtract(int a, int b) {
	        return a - b;
	    }

	    static int multiply(int a, int b) {
	        return a * b;
	    }

	    static int remainder(int a, int b) {
	        return a % b;
	    }

	    static int maximum(int a, int b) {
	        return (a > b) ? a : b;
	    }

	    static int minimum(int a, int b) {
	        return (a < b) ? a : b;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first number: ");
	        int num1 = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int num2 = sc.nextInt();

	        int choice;
	        do {
	            System.out.println("\n===== DIGITAL CALCULATOR MENU =====");
	            System.out.println("1. Add");
	            System.out.println("2. Subtract");
	            System.out.println("3. Multiply");
	            System.out.println("4. Remainder");
	            System.out.println("5. Maximum");
	            System.out.println("6. Minimum");
	            System.out.println("7. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.println("Sum = " + add(num1, num2));
	                    break;
	                case 2:
	                    System.out.println("Difference = " + subtract(num1, num2));
	                    break;
	                case 3:
	                    System.out.println("Product = " + multiply(num1, num2));
	                    break;
	                case 4:
	                    System.out.println("Remainder = " + remainder(num1, num2));
	                    break;
	                case 5:
	                    System.out.println("Maximum = " + maximum(num1, num2));
	                    break;
	                case 6:
	                    System.out.println("Minimum = " + minimum(num1, num2));
	                    break;
	                case 7:
	                    System.out.println("Exiting... Thank you!");
	                    break;
	                default:
	                    System.out.println("Invalid choice! Please try again.");
	            }
	        } while (choice != 7);

	        sc.close();
	    }
	}



