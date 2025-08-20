package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class EvenOddBubbleSelectionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Input elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Separate into odd and even
        int[] odd = new int[n];
        int[] even = new int[n];
        int oddCount = 0, evenCount = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                even[evenCount++] = num;
            } else {
                odd[oddCount++] = num;
            }
        }

        // Sort odd using Bubble Sort
        for (int i = 0; i < oddCount - 1; i++) {
            for (int j = 0; j < oddCount - 1 - i; j++) {
                if (odd[j] > odd[j + 1]) {
                    int temp = odd[j];
                    odd[j] = odd[j + 1];
                    odd[j + 1] = temp;
                }
            }
        }

        // Sort even using Selection Sort
        for (int i = 0; i < evenCount - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < evenCount; j++) {
                if (even[j] < even[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = even[minIndex];
            even[minIndex] = even[i];
            even[i] = temp;
        }

        // Print sorted odd numbers
        System.out.print("Odd numbers (Bubble Sorted): ");
        for (int i = 0; i < oddCount; i++) {
            System.out.print(odd[i] + " ");
        }
        System.out.println();

        // Print sorted even numbers
        System.out.print("Even numbers (Selection Sorted): ");
        for (int i = 0; i < evenCount; i++) {
            System.out.print(even[i] + " ");
        }
        System.out.println();
    }
}
