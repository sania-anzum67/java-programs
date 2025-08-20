package Arrays;

import java.util.Scanner;

public class TwoSumLeetCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the size of an array: ");
        int n = sc.nextInt();

        // Declare array
        int[] a = new int[n];

        // Input array elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            a[i] = sc.nextInt();
        }

        // Input target value
        System.out.print("Enter the target number: ");
        int target = sc.nextInt();

        // Find two sum
        boolean found = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] + a[j] == target) {
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Numbers: " + a[i] + " + " + a[j] + " = " + target);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No two numbers found with sum = " + target);
        }

        sc.close();
    }
}
