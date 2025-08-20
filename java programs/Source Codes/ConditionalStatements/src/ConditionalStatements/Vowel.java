package ConditionalStatements;
import java.util.Scanner;

	public class Vowel {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("Enter Character:");
	        char ch = sc.next().charAt(0);
	        
	        // Convert to lowercase for easy comparison
	        ch = Character.toLowerCase(ch);
	        
	        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
	            System.out.println(ch + " is a vowel");
	        } else {
	            System.out.println(ch + " is not a vowel");
	        }
	        
	        sc.close();
	    }
	}


