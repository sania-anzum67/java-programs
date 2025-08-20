package stringManipulations;


	import java.util.Scanner;

	public class PasswordCheck {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input password
	        System.out.print("Enter your password: ");
	        String password = sc.nextLine();

	        // Flags
	        boolean hasUpper = false;
	        boolean hasLower = false;
	        boolean hasDigit = false;
	        boolean hasSpecial = false;

	        // Check length
	        if (password.length() < 8) {
	            System.out.println("❌ Password must be at least 8 characters long.");
	            return;
	        }

	        // Loop through each character
	        for (int i = 0; i < password.length(); i++) {
	            char ch = password.charAt(i);

	            if (Character.isUpperCase(ch)) {
	                hasUpper = true;
	            } else if (Character.isLowerCase(ch)) {
	                hasLower = true;
	            } else if (Character.isDigit(ch)) {
	                hasDigit = true;
	            } else {
	                hasSpecial = true; // Anything else is special
	            }
	        }

	        // Final Check
	        if (hasUpper && hasLower && hasDigit && hasSpecial) {
	            System.out.println("✅ Strong Password!");
	        } else {
	            System.out.println("❌ Weak Password! Must contain:");
	            if (!hasUpper) System.out.println("- At least one uppercase letter");
	            if (!hasLower) System.out.println("- At least one lowercase letter");
	            if (!hasDigit) System.out.println("- At least one digit");
	            if (!hasSpecial) System.out.println("- At least one special character");
	        }

	        sc.close();
	    }
	}


