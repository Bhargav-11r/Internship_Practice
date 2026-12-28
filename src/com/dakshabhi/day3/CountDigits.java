package com.dakshabhi.day3;

import java.util.Scanner;

public class CountDigits {
	

	void count() {
		System.out.println("Enter a number to count the digits ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int count = 0;
		while (num != 0) {
			num /= 10;
			count++;
		}
		System.out.println("Total digits are : " + count);
		sc.close();
	}
	
	public static void main(String[] args) {
		CountDigits cd = new CountDigits();
		cd.count();
	}

}
