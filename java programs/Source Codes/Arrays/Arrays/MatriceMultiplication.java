package Arrays;

import java.util.Scanner;

public class MatriceMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     
        System.out.print("Enter number of rows of 1st matrix: ");
        int n = sc.nextInt();
        System.out.print("Enter number of columns of 1st matrix: ");
        int m = sc.nextInt();
        System.out.print("Enter number of columns of 2nd matrix: ");
        int o = sc.nextInt();

      
        int[][] arr1 = new int[n][m];
        int[][] arr2 = new int[m][o];
        int[][] arr3 = new int[n][o];

      
        System.out.println("Enter elements of first matrix (" + (n * m) + " numbers): ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }

      
        System.out.println("Enter elements of second matrix (" + (m * o) + " numbers): ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < o; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nFirst Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nSecond Matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < o; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }

       
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < o; j++) {
                arr3[i][j] = 0;
                for (int k = 0; k < m; k++) {
                    arr3[i][j] += arr1[i][k] * arr2[k][j];
                }
            }
        }

        System.out.println("\nResultant Matrix (Multiplication):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < o; j++) {
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
