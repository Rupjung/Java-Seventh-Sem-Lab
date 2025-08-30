package Functions;

import java.util.Scanner;

public class Palindrome {
    public static void isPalindrome(String input) {
        StringBuilder reversed = new StringBuilder();

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }

        if (input.contentEquals(reversed)) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }
    }

    // Main method to test
    public static void main(String[] args) {
        String word;
        System.out.println("Enter a string:");
        Scanner scan = new Scanner(System.in);
        word = scan.nextLine();
        isPalindrome(word);
    }
}
