package Functions;


	public class PassByValueExample {
	    
	    // Method that tries to add 10 to a number
	    static void addTen(int num) {
	        num = num + 10;   // This changes only the local copy
	        System.out.println("Inside method, num = " + num);
	    }
	    
	    public static void main(String[] args) {
	        int number = 20;
	        System.out.println("Before method call, number = " + number);

	        addTen(number);  // Passing number to method

	        System.out.println("After method call, number = " + number);
	    }
	}


