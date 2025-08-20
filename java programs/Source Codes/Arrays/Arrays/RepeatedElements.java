package Arrays;

import java.util.Scanner;

public class RepeatedElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements in n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int j = 0; j < n; j++) {
            arr[j] = sc.nextInt();
        }

        boolean found = false; // To check if duplicates exist

        System.out.println("Repeated elements and their index values:");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("Element " + arr[i] + " found at indices " + i + " and " + j);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No repeated elements found.");
        }
    }
}
