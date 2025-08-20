package DataTypes;
import java.util.Scanner;

public class StudentReport {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input details
	        System.out.println("Enter your name:");
	        String name = sc.nextLine();

	        System.out.println("Enter your class:");
	        int study = sc.nextInt();

	        System.out.println("Enter your marks in Maths, Java, English, Python:");
	        int maths = sc.nextInt();
	        int java = sc.nextInt();
	        int eng = sc.nextInt();
	        int python = sc.nextInt();

	        System.out.println("Enter your Gender as female(f), male(m), others(o):");
	        char gender = sc.next().charAt(0);

	        // Calculate total, average, percentage
	        double total = maths + java + eng + python;
	        double avg = total / 4.0;
	        double percent = (total / 400.0) * 100;

	        // Determine pass/fail
	        String result = (total > 200) ? "Pass" : "Fail";

	        // Output results
	        System.out.println("\n--- Student Report ---");
	        System.out.println("Name: " + name);
	        System.out.println("Class: " + study);
	        System.out.println("Gender: " + gender);
	        System.out.println("Total Marks: " + total);
	        System.out.println("Average Marks: " + avg);
	        System.out.println("Percentage: " + percent + "%");
	        System.out.println("Result: " + result);

	        sc.close();
	    }
	}
   

