package stringManipulations;


	import java.util.Scanner;

	public class VowelsConsonantsSplit {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input string
	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        // Convert to lowercase for easy comparison
	        String lowerStr = str.toLowerCase();

	        String vowels = "";
	        String consonants = "";

	        for (int i = 0; i < lowerStr.length(); i++) {
	            char ch = lowerStr.charAt(i);

	            // Check if character is alphabet
	            if (Character.isLetter(ch)) {
	                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
	                    vowels = vowels + ch;   // Add to vowels
	                } else {
	                    consonants = consonants + ch; // Add to consonants
	                }
	            }
	        }

	        // Output
	        System.out.println("Vowels: " + vowels);
	        System.out.println("Consonants: " + consonants);

	        sc.close();
	    }
	}



