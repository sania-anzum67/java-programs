package TypeCasting;

public class TypeCastingDemo {
	    public static void main(String[] args) {
	        // Implicit Type Casting (small → large)
	        int num = 10;
	        double doubleNum = num; // automatic
	        System.out.println("Implicit Casting (int to double): " + doubleNum);

	        // Explicit Type Casting (large → small)
	        double value = 9.78;
	        int intValue = (int) value; // manual
	        System.out.println("Explicit Casting (double to int): " + intValue);
	    }
	}


