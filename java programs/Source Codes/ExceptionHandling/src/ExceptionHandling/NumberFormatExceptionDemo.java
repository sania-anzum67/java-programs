package ExceptionHandling;


	import java.util.Scanner;

	public class NumberFormatExceptionDemo {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number string: ");
	        String input = sc.nextLine();
	        try {
	            int num = Integer.parseInt(input); // may throw NumberFormatException
	            System.out.println("Converted number: " + num);
	        } catch (NumberFormatException e) {
	            System.out.println("Error: Invalid number format!");
	        } finally {
	            System.out.println("Number format operation completed.");
	        }
	        sc.close();
	    }
	}



