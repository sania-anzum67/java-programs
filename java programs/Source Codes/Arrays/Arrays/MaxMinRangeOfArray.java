package Arrays;

import java.util.Scanner;

public class MaxMinRangeOfArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        // Input elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Print elements
        System.out.println("\nArray elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        // Initialize max and min
        int max = a[0];
        int min = a[0];

        // Find max and min
        for (int i = 1; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }

        // Print results
        System.out.println("\nMaximum element = " + max);
        System.out.println("Minimum element = " + min);
        System.out.println("Range = " + (max - min));

        sc.close();
    }
}
