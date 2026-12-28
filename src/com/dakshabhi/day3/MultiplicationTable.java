package com.dakshabhi.day3;

import java.util.Scanner;

public class MultiplicationTable {

	void mulTable() {
		Scanner sc = new Scanner(System.in);
		int[] table = new int[11];
		System.out.println("Enter a number for multiplication");
		int num = sc.nextInt();
		
		for (int i = 1; i <= 10; i++) {
			 table[i] = i*num;
		}
		System.out.println("Multilplication table for " + num + " :");
		for(int i = 1; i <= 10; i++) {
			System.out.println(table[i]);
		}
		
		sc.close();
	}
	public static void main(String[] args) {
		MultiplicationTable mlt = new MultiplicationTable();
		mlt.mulTable();
	}

}
