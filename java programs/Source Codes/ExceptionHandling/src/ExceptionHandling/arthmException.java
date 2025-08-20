package ExceptionHandling;

import java.util.Scanner;

public class arthmException {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		try {
			System.out.println("enter numerator:");
			int num=sc.nextInt();
			System.out.println("enter denorator:");
			int den=sc.nextInt();
			if(den==0) {
				throw new ArithmeticException ("denominator cannot be zero!");
			}
			int result = num/den;
			System.out.println("result:" +result);
		}
		catch(ArithmeticException e ) {
			System.out.println("Error:" +e.getMessage());
		}catch(Exception e) {
			System.out.println("Something went wrong" +e);
		}finally {
			System.out.println("Execution  completed ,closing resources" );
			sc.close();
		}
	}
}
