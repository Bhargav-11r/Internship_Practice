package com.dakshabhi.day3;
import java.util.Scanner;
public class CheckPallindrome {
	
	void pallindrome() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number to check pallindrome");
		int num = sc.nextInt();
		int original = num;
		int reverse = 0;
		while (num > 0) {
			int digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num / 10;
		}
		if (original == reverse) {
			System.out.println("Number is pallindrome");
		} else {
			System.out.println("Number is not pallindrome");
		}
		sc.close();
	}

	public static void main(String[] args) {
		CheckPallindrome cp = new CheckPallindrome();
		cp.pallindrome();
	}
	
}

