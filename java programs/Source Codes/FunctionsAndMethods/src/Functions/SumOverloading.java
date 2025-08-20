package Functions;


	// Method Overloading Example: Sum
	public class SumOverloading {

	    // Method to add 2 integers
	    public int sum(int a, int b) {
	        return a + b;
	    }

	    // Method to add 3 integers
	    public int sum(int a, int b, int c) {
	        return a + b + c;
	    }

	    // Method to add 2 doubles
	    public double sum(double a, double b) {
	        return a + b;
	    }

	    // Method to add 4 integers
	    public int sum(int a, int b, int c, int d) {
	        return a + b + c + d;
	    }

	    public static void main(String[] args) {
	        SumOverloading obj = new SumOverloading();

	        System.out.println("Sum of 2 integers (10+20): " + obj.sum(10, 20));
	        System.out.println("Sum of 3 integers (10+20+30): " + obj.sum(10, 20, 30));
	        System.out.println("Sum of 2 doubles (10.5+20.3): " + obj.sum(10.5, 20.3));
	        System.out.println("Sum of 4 integers (10+20+30+40): " + obj.sum(10, 20, 30, 40));
	    }
	}



