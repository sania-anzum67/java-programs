package Arrays;

import java.util.Scanner;

public class SelectionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements in n:");
        int n = sc.nextInt();

        int a[] = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Selection Sort
        for (int i = 0; i < n - 1; i++) {
            int min = i; // assume current index is min
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[min]) { // find smaller element
                    min = j;
                }
            }
            // Swap a[i] and a[min]
            int temp = a[min];
            a[min] = a[i];
            a[i] = temp;
        }

        System.out.println("Sorted array is:");
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}
