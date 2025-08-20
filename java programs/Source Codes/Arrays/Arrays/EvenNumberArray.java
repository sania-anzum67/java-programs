package Arrays;
import java.util.Scanner;
public class EvenNumberArray {
	public static void main(String [] args) {
	Scanner sc=new Scanner(System.in);
		 System.out.println("enter the size of an array:");
		 int n=sc.nextInt();
		int  a[]=new int[n];
		for(int i=0;i<n;i++) {
			 System.out.println("enter the number:");
			 a[i]=sc.nextInt();
	 }
	 System.out.println("number at even indexes:");
	 for(int i=0;i<n;i=i+2) {
		 System.out.println(i +" "+a[i]);
	 }
	 System.out.println("even  number:");
	 for(int i=0;i<n;i++) {
		 if(a[i]%2==0) {
			 System.out.println(a[i]);
	 };
	 }
	 
	

	
	
}
}
