package Arrays;

import java.util.Scanner;

public class DeletionfromAnyPosition {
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

        // Menu
        System.out.println("\nChoose Deletion Type:");
        System.out.println("1. Delete from Start");
        System.out.println("2. Delete from Middle (specific position)");
        System.out.println("3. Delete from End");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: // Delete from start
                for (int i = 0; i < n - 1; i++) {
                    arr[i] = arr[i + 1];
                }
                n--;
                break;

            case 2: // Delete from middle (any position)
                System.out.print("Enter position to delete (1 to " + n + "): ");
                int pos = sc.nextInt();
                if (pos < 1 || pos > n) {
                    System.out.println("Invalid position!");
                    return;
                }
                for (int i = pos - 1; i < n - 1; i++) {
                    arr[i] = arr[i + 1];
                }
                n--;
                break;

            case 3: // Delete from end
                n--;
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        // Print updated array
        System.out.println("\nArray after deletion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
