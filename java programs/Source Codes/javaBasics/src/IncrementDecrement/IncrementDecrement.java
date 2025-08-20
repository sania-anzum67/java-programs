package IncrementDecrement;

public class IncrementDecrement {
	    public static void main(String[] args) {
	        int num = 5;

	        // Pre-increment: ++num (increment first, then use)
	        System.out.println("Pre-increment (++num): " + (++num)); // num becomes 6, then printed

	        // Post-increment: num++ (use first, then increment)
	        System.out.println("Post-increment (num++): " + (num++)); // prints 6, then num becomes 7
	        System.out.println("After Post-increment, num: " + num);  // prints 7

	        // Pre-decrement: --num (decrement first, then use)
	        System.out.println("Pre-decrement (--num): " + (--num)); // num becomes 6, then printed

	        // Post-decrement: num-- (use first, then decrement)
	        System.out.println("Post-decrement (num--): " + (num--)); // prints 6, then num becomes 5
	        System.out.println("After Post-decrement, num: " + num);  // prints 5
	    }
	}


