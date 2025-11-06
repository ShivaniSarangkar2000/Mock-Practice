package Questions;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int reversed = 0;

        // Reverse the number
        while (num != 0) {
            int digit = num % 10;           // get the last digit
            reversed = reversed * 10 + digit; // build the reversed number
            num = num / 10;                 // remove the last digit
        }

        // Display the reversed number
        System.out.println("Reversed number: " + reversed);

        sc.close();
    }
}

