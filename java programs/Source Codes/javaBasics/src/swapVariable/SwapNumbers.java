package swapVariable;

public class SwapNumbers {
	    public static void main(String[] args) {
	        int a = 5, b = 10;

	        System.out.println("Before Swap: a = " + a + ", b = " + b);

	        a = a + b; // 15
	        b = a - b; // 5
	        a = a - b; // 10

	        System.out.println("After Swap: a = " + a + ", b = " + b);
	    }
	}


