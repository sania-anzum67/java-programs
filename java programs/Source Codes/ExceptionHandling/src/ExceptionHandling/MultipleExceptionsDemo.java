package ExceptionHandling;


	import java.util.Scanner;

	public class MultipleExceptionsDemo {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        try {
	            System.out.print("Enter numerator: ");
	            int a = sc.nextInt();
	            System.out.print("Enter denominator: ");
	            int b = sc.nextInt();
	            
	            int[] arr = {10, 20};
	            int result = a / b; // may throw ArithmeticException
	            System.out.println("Result: " + result);

	            System.out.println("Access array element: " + arr[5]); // may throw ArrayIndexOutOfBoundsException
	        } catch (ArithmeticException e) {
	            System.out.println("Arithmetic Error: Cannot divide by zero!");
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Array Error: Index out of bounds!");
	        } finally {
	            System.out.println("Multiple exception operation completed.");
	        }
	        sc.close();
	    }
	}



