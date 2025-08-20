package CubeRoot;
import java.util.Scanner;

public class CubeRoot {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Taking input
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        // Calculating cube
	        int cube = num * num * num;

	        // Display result
	        System.out.println("Cube of " + num + " is: " + cube);

	        sc.close();
	    }
	}


