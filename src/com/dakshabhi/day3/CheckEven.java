package com.dakshabhi.day3;
import java.util.Scanner;
public class CheckEven {
	
	void even(){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number to check even or odd");
	int num = sc.nextInt();
	if(num % 2 == 0) {
		System.out.println("Numberis even");
	}
	else {
		System.out.println("Number is odd");
	}
	sc.close();
}
	public static void main(String[] args) {
		CheckEven ce = new CheckEven();
		ce.even();
	}
	

}
