package Functions;

	import java.util.Scanner;

	public class PassByValueSwitch {

	    // Method to add user input number with a chosen case value
	    static void addNumber(int num, int choice) {
	        int result = num; // copy of num (pass by value)

	        switch (choice) {
	            case 1: result += 10; break;
	            case 2: result += 20; break;
	            case 3: result += 30; break;
	            case 4: result += 40; break;
	            case 5: result += 50; break;
	            default: 
	                System.out.println("Invalid choice!");
	                return;
	        }

	        System.out.println("Inside method (after addition) = " + result);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // User enters a number
	        System.out.print("Enter a number: ");
	        int number = sc.nextInt();

	        // User chooses which value to add
	        System.out.println("Choose which number to add:");
	        System.out.println("1. Add 10");
	        System.out.println("2. Add 20");
	        System.out.println("3. Add 30");
	        System.out.println("4. Add 40");
	        System.out.println("5. Add 50");
	        int choice = sc.nextInt();

	        System.out.println("Before method call, number = " + number);
	        addNumber(number, choice);  // pass by value
	        System.out.println("After method call, number = " + number);
	    }
	}



