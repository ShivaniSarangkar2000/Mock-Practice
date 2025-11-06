package practice.test;

public class Palindrome {

	public boolean Ispalindrome(int n) {
		int original = n;
		int reverse = 0;
		while (n > 0) {
			int digit = n % 10;
			reverse = reverse * 10 + digit;
			n = n / 10;
		}
		return original == reverse;

	}

	}
	

