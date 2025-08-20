package stringManipulations;


	import java.util.Scanner;

	public class PalindromeCheck {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input string
	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        // Convert to lowercase for ignoring case
	        String lowerStr = str.toLowerCase();

	        // Reverse string manually using charAt()
	        String reversed = "";
	        for (int i = lowerStr.length() - 1; i >= 0; i--) {
	            reversed = reversed + lowerStr.charAt(i);
	        }

	        // Check palindrome using equalsIgnoreCase()
	        if (lowerStr.equalsIgnoreCase(reversed)) {
	            System.out.println(str + " is a Palindrome.");
	        } else {
	            System.out.println(str + " is NOT a Palindrome.");
	        }

	        sc.close();
	    }
	}



