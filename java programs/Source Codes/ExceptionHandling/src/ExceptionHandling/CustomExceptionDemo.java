package ExceptionHandling;


	import java.util.Scanner;

	// Define a custom exception
class AgeException extends Exception {
	    public AgeException(String message) {
	        super(message);
	    }
	}

	public class CustomExceptionDemo {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter your age: ");
	        int age = sc.nextInt();
	        try {
	            if (age < 18) {
	                throw new AgeException("You must be at least 18 years old!");
	            } else {
	                System.out.println("Access granted.");
	            }
	        } catch (AgeException e) {
	            System.out.println("Custom Exception: " + e.getMessage());
	        } finally {
	            System.out.println("Custom exception check completed.");
	        }
	        sc.close();
	    }
	}



