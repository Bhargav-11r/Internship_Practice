package com.dakshabhi.day3;
import java.util.Scanner;

public class SumOfDigit {
	
	void sumOfDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find sum of digits");
		int number = sc.nextInt();
		int sum = 0;
		while(number > 0) {
			int digit = number%10;
			sum = sum+digit;
			number = number/10;
		}
		System.out.println("Sum of all digit is :"+sum);
		sc.close();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SumOfDigit sod  = new SumOfDigit();
		sod.sumOfDigit();

	}

}
