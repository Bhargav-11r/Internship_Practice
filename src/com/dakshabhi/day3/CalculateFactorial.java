package com.dakshabhi.day3;
import java.util.Scanner;

public class CalculateFactorial {
	
	void factorial(){
		System.out.println("Enter number to calculate factorial ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int factorial = 1;
		for(int i = 1; i <= num;i++) {
			  factorial = factorial * i;
		}
		System.out.println("Factorial of "+num+" is : "+factorial);
		sc.close();
	
	}
	
	public static void main(String[] args) {
		CalculateFactorial cf = new CalculateFactorial();
		cf.factorial();
	

}
}