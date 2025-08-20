package Functions;


	import java.util.Scanner;

	public class CalculatorOverloading {

	    // Method with 2 parameters (for 2 numbers)
	    public int calculate(int a, int b, char op) {
	        switch (op) {
	            case '+': return a + b;
	            case '-': return a - b;
	            case '*': return a * b;
	            case '/': return b != 0 ? a / b : 0; // avoid divide by zero
	            case '%': return b != 0 ? a % b : 0;
	            default: 
	                System.out.println("Invalid Operator!");
	                return 0;
	        }
	    }

	    // Method with 3 parameters (for 3 numbers)
	    public int calculate(int a, int b, int c, char op) {
	        switch (op) {
	            case '+': return a + b + c;
	            case '*': return a * b * c;
	            case '-': return a - b - c;
	            default: 
	                System.out.println("Invalid Operator for 3 numbers!");
	                return 0;
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        CalculatorOverloading calc = new CalculatorOverloading();

	        System.out.println("Menu Calculator (Method Overloading)");
	        System.out.println("1. Two Numbers");
	        System.out.println("2. Three Numbers");
	        System.out.print("Enter choice: ");
	        int choice = sc.nextInt();

	        if (choice == 1) {
	            System.out.print("Enter two numbers: ");
	            int x = sc.nextInt();
	            int y = sc.nextInt();
	            System.out.print("Enter operator (+, -, *, /, %): ");
	            char op = sc.next().charAt(0);

	            int result = calc.calculate(x, y, op);
	            System.out.println("Result = " + result);
	        } 
	        else if (choice == 2) {
	            System.out.print("Enter three numbers: ");
	            int x = sc.nextInt();
	            int y = sc.nextInt();
	            int z = sc.nextInt();
	            System.out.print("Enter operator (+, -, *): ");
	            char op = sc.next().charAt(0);

	            int result = calc.calculate(x, y, z, op);
	            System.out.println("Result = " + result);
	        } 
	        else {
	            System.out.println("Invalid choice!");
	        }

	        sc.close();
	    }
	}



