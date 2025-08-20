package Functions;

	class Number {
	    int value;
	}

	public class PassByReferenceExample {
	    
	    // Method that modifies object
	    static void modify(Number num) {
	        num.value = num.value + 50;  // changing the value
	        System.out.println("Inside method: value = " + num.value);
	    }

	    public static void main(String[] args) {
	        Number n = new Number();
	        n.value = 10;

	        System.out.println("Before method call: value = " + n.value);

	        // Passing object (reference type)
	        modify(n);

	        System.out.println("After method call: value = " + n.value);
	    }
	}



