package Arrays;

import java.util.Scanner;

public class RemoveElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements in n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the value of element to remove: ");
        int val = sc.nextInt();

        // Removing element by shifting
        int k = 0; // New length after removal
        for (int i = 0; i < n; i++) {
            if (arr[i] != val) {
                arr[k++] = arr[i];
            }
        }

        if (k == n) {
            System.out.println("Element " + val + " not found in the array.");
        } else {
            System.out.println("Array after removing " + val + ":");
            for (int i = 0; i < k; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
