package Functions;


	import java.util.Scanner;

	class ArmstrongOverloading {

	    // Method for 3-digit Armstrong number
	    public boolean isArmstrong(int num) {
	        int original = num;
	        int sum = 0;

	        while (num > 0) {
	            int digit = num % 10;
	            sum += digit * digit * digit; // cube of digit
	            num /= 10;
	        }
	        return sum == original;
	    }

	    // Overloaded method for n-digit Armstrong number
	    public boolean isArmstrong(int num, int digits) {
	        int original = num;
	        int sum = 0;

	        while (num > 0) {
	            int digit = num % 10;
	            sum += Math.pow(digit, digits); // digit^digits
	            num /= 10;
	        }
	        return sum == original;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        ArmstrongOverloading obj = new ArmstrongOverloading();

	        System.out.print("Enter a number: ");
	        int number = sc.nextInt();

	        // Case 1: Check for 3-digit Armstrong
	        if (number >= 100 && number <= 999) {
	            if (obj.isArmstrong(number)) {
	                System.out.println(number + " is a 3-digit Armstrong number.");
	            } else {
	                System.out.println(number + " is NOT a 3-digit Armstrong number.");
	            }
	        }

	        // Case 2: Check for n-digit Armstrong
	        int digits = String.valueOf(number).length();
	        if (obj.isArmstrong(number, digits)) {
	            System.out.println(number + " is an Armstrong number (" + digits + "-digit check).");
	        } else {
	            System.out.println(number + " is NOT an Armstrong number (" + digits + "-digit check).");
	        }
	    }
	


}
