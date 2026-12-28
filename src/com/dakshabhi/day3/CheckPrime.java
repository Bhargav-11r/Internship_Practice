package com.dakshabhi.day3;
import java.util.Scanner;
public class CheckPrime {
	
	void cPrime() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check even or odd ");
		int num = sc.nextInt();
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				System.out.println("Nmber " + num + " is even");
				break;
			} else {
				System.out.println("Number is not prime");
			}
		}
		sc.close();

	}
	
	public static void main(String[] args) {
		CheckPrime cPrime = new CheckPrime();
		cPrime.cPrime();
	}
	
}
