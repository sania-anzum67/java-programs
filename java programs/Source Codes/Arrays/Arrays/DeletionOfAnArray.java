package Arrays;

import java.util.Scanner;

public class DeletionOfAnArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size of array
        System.out.print("Enter number of elements in array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input position to delete
        System.out.print("Enter the position to delete (1 to " + n + "): ");
        int pos = sc.nextInt();

        // Validate position
        if (pos < 1 || pos > n) {
            System.out.println("Invalid position!");
        } else {
            // Shift elements left from pos
            for (int i = pos - 1; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            n--; // Reduce size after deletion

            // Print updated array
            System.out.println("Array after deletion:");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
}
