package Mathfunction;

	public class MathFunctionDemo {
	    public static void main(String[] args) {
	        double num = -9.5;

	        System.out.println("Square root of 16: " + Math.sqrt(16));
	        System.out.println("2 raised to 3: " + Math.pow(2, 3));
	        System.out.println("Absolute value: " + Math.abs(num));
	        System.out.println("Ceil of -9.5: " + Math.ceil(num));
	        System.out.println("Floor of -9.5: " + Math.floor(num));
	        System.out.println("sqrt of function: " + Math.sqrt(9));
	        System.out.println("cube root of function: " + Math.cbrt(3));

	        // Random number between 0 and 1
	        System.out.println("Random number (0-1): " + Math.random());

	        // Random number between 1 and 100
	        int randomInt = (int)(Math.random() * 100) + 1;
	        System.out.println("Random number (1-100): " + randomInt);
	    }
	}


