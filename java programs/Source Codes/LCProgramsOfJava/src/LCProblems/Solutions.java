import java.util.Scanner;

public class Solutions {
    // Method to check if a number is palindrome
    public boolean isPalindrome(int x) {
        // Negative numbers and numbers ending with 0 (except 0 itself) are not palindromes
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;

        int reversedHalf = 0;

        // Build the reversed half of the number
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }

        // For even length -> x == reversedHalf
        // For odd length -> x == reversedHalf / 10
        return (x == reversedHalf) || (x == reversedHalf / 10);
    }
public class main{
    // ✅ Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Solutions sol = new Solutions();  // Create object
        boolean result = sol.isPalindrome(num);

        if (result) {
            System.out.println(num + " is a Palindrome.");
        } else {
            System.out.println(num + " is NOT a Palindrome.");
        }

        sc.close();
    }
}
}