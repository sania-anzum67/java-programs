package Arrays;

import java.util.Scanner;

public class occurenceFrequencyofArray {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of elements in n: ");
	        int n = sc.nextInt();
	        int[] arr = new int[n];
	        System.out.println("Enter " + n + " elements: ");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }
	        System.out.print("Enter the target element: ");
	        int target = sc.nextInt();
	        for(int i=0;i<n;i++) {
		    	if(arr[i]==target) {
		    		System.out.println("number found at :" +i);
		    		break;
		    	}
		    	int frequency=0;
		    	int count=-1;
		    	 for(i=0;i<n;i++) {
				    	if(arr[i]==target) {
				    		if(frequency==0) {
				    		System.out.println("the first occurence:" +i);
				    	}
				    	frequency++;
				    	count=i;
				    	}
		    	 }
		    if (frequency>0) {
		    			System.out.println("total occurs:" +frequency);
		    			System.out.println("last occurs:" +(count+1));
		    			
		    		}
		    	
}
	 }
}

