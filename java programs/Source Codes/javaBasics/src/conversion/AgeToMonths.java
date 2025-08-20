package conversion;

	import java.util.Scanner;

	public class AgeToMonths {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter your age in years: ");
	        int years = sc.nextInt();

	        int months = years * 12;

	        System.out.println("You are approximately " + months + " months old.");

	        sc.close();
	    }
	}


