package ExceptionHandling;

	public class ArrayIndexOutOfBoundsDemo {
	    public static void main(String[] args) {
	        int[] arr = {10, 20, 30};
	        try {
	            System.out.println("Accessing 5th element: " + arr[4]); // invalid index
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Error: Array index out of bounds!");
	        } finally {
	            System.out.println("Array operation completed.");
	        }
	    }
	}



