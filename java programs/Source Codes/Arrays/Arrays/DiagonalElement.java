package Arrays;

import java.util.Scanner;

public class DiagonalElement {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	     
	        System.out.print("Enter number of rows: ");
	        int n = sc.nextInt();
	        System.out.print("Enter number of columns: ");
	        int m = sc.nextInt();

	        int[][] arr1 = new int[n][m];
	        int[][] arr2=new int[m][n];
	        System.out.println("Enter elements of first matrix (" + (n * m) + " numbers): ");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < m; j++) {
	                arr1[i][j] = sc.nextInt();
	            }
	        }
	        System.out.println("\nFirst Matrix:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < m; j++) {
	                System.out.print(arr1[i][j] + " ");
	            }
	            System.out.println();

	        }
	        System.out.println();

	        System.out.println("Diagonal elements");
	        
	        for (int i = 0; i < m;i++) {
	            for (int j = 0; j < m; j++) {
	            	if((i==j)||(i+j==m-1))
	            	{
	            		 if(arr1[i][j]%2==0) 
	            			 arr2[i][j]=arr1[i][j];
	            		 else
	            			 arr2[i][j]= arr1[i][j]+1;
	            	}
	            		 else
	            			 arr2[i][j]= arr1[i][j];
	            			 
	            			 
	            	}
	         }for (int i = 0; i < m;i++) {
		            for (int j = 0; j < m; j++) {
	        
	        	System.out.print(arr2[i][j] + " ");
	        }
		            System.out.println();
		            
		            
	           

}
	 }
}
