package Questions;

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int reversed = 0;

        // Reverse the number
        while (num != 0) {
            int digit = num % 10;          // get last digit
            reversed = reversed * 10 + digit; // build reversed number
            num = num / 10;                // remove last digit
        }

        // Check if original and reversed are the same
        if (original == reversed)
            System.out.println(original + " is a Palindrome Number.");
        else
            System.out.println(original + " is NOT a Palindrome Number.");

        sc.close();
    }
}

