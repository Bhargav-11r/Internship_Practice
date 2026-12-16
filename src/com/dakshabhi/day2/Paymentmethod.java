package com.dakshabhi.day2;

import java.util.Scanner;

interface payment {
	void pay();
}
class googlePay implements payment {
	// Scanner sc = new Scanner(System.in);
	public void pay() {
		System.out.println("Paying using Google Pay");
		System.out.println("Enter GooglePay details:");
	}
}

class phonePay implements payment {
	// Scanner sc = new Scanner(System.in);

	public void pay() {
		System.out.println("Paying using PhonePay");
		System.out.println("Enter PhonePay details:");
	}
}

class UPI implements payment {
	// Scanner sc = new Scanner(System.in);
	public void pay() {
		System.out.println("Paying using UPI");
		System.out.println("Enter UPI details:");
	}
}


public class Paymentmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		googlePay gpay = new googlePay();
		phonePay phonepay = new phonePay();
		UPI upi = new UPI();
		int choice;
		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("Select a payment method :");
			System.out.println("1. GooglePay\n2.PhonePay\n3.UPI ID\n4.exit");
			choice = sc.nextInt();
			if (choice == 1) {
				gpay.pay();
			} else if (choice == 2) {
				phonepay.pay();
			} else if (choice == 3) {
				upi.pay();
			} else if (choice == 4) {
				System.out.println("Exiting");
				break;
			}

		}
		sc.close();
	}
}
