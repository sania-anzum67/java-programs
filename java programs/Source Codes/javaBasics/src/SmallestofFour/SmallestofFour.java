
package SmallestofFour;
import java.util.Scanner;

	public class SmallestofFour {
		public static void main(String [] args) {
			Scanner sc = new Scanner (System.in);
			System.out.println("enter 4 numbers");
			int a=sc.nextInt();
			int b=sc.nextInt();
			int c=sc.nextInt();
			int d=sc.nextInt();
			int e= Math.min(a, b);
			int f = Math.min(e,c);
			int g = Math.min(f,d);
			System.out.println(g);
			
			
		}	
	}

