package com.dakshabhi.day3;

import java.util.Scanner;

public class ReverseANumber {

	void revNum(int num, int reverse) {

		
		if (num == 0) {
			System.out.println("Reverse :" + reverse);
			return;
		}
			int digit = num % 10;
			
			reverse = reverse * 10 + digit;
			
			num = num / 10;	
			
			revNum(num, reverse);
			
		}
		
	
	public static void main(String[] args) {
		ReverseANumber rev = new ReverseANumber();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number to reverse ");
		int num = sc.nextInt();
		int reverse = 0;
		rev.revNum(num, reverse);
		sc.close();
	}

}
