package Arrays;

import java.util.Scanner;

public class SumOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.print("Enter elements of first array: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();
        int[] b = new int[m];

        System.out.print("Enter elements of second array:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
       
        // Result array size = max(n,m)
        int c[] = new int[(n > m) ? n : m];
        int l = c.length;

        System.out.println("\nSum of arrays:");
        for (int i = 0; i < l; i++) {
            int valA = (i < n) ? a[i] : 0; // (i < n) ? a[i] : 0 If index i is valid for array a → take a[i].Else → use 0 (acts like "no element").
            int valB = (i < m) ? b[i] : 0; // use 0 if index is out of range
            c[i] = valA + valB;
            System.out.println("Sum array: " + i+  ":" + "[" +c[i]+  "]");
        }

        sc.close();
    }
}
