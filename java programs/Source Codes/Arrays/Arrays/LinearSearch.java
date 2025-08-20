package Arrays;

import java.util.Scanner;

public class LinearSearch {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number of elements in n:" );
		int n= sc.nextInt();
		System.out.println("enter Search element:" );
		int num= sc.nextInt();
		int[] arr=new int[n];
		System.out.println("enter" +n+ " elements:" );
	    for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
			
		}
	    for(int i=0;i<n;i++) {
	    	if(arr[i]==num) {
	    		System.out.println("number found at :" +i);
	    		break;
	    	}
	    }
	}
}


