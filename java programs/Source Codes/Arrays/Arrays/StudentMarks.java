package Arrays;

import java.util.Scanner;

public class StudentMarks {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter number of elements in n: ");
    int n = sc.nextInt();
    String [] arr1 = new String[n];
    System.out.println("Enter " + n + " Names of students: ");
    for (int i = 0; i < n; i++) {
        arr1[i] = sc.nextLine();
    }
    int[] arr2 = new int[n];
    System.out.println("Enter " + n + " Marks ");
    for (int j= 0; j < n; j++) {
        arr2[j] = sc.nextInt();
    }
    for (int i = 0; i < n-1; i++) {
        for (int j = 0; j < n - 1 - i; j++) {
            if (arr2[j] > arr2[j + 1]) {
                int temp = arr2[j];
                arr2[j] = arr2[j + 1];
                arr2[j + 1] = temp;
            }
        }
    }
    System.out.println("Sorted array using Bubble Sort:");
    for (int i = 0; i < n; i++) {
        System.out.println(arr1[i]+ " " +arr2[i] + " ");
    }
    System.out.println();
    }
}


    
