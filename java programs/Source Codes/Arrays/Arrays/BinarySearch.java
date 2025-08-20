package Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements in n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter search element: ");
        int num = sc.nextInt();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted array is: ");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
        int start = 0, end = n - 1;
        boolean found = false;
        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == num) {
                System.out.println("Element " + num + " found at index: " + mid);
                found = true;
                break;
            } else if (arr[mid] > num) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        if (!found) {
            System.out.println("Element " + num + " not found in array.");
        }
    }
}
