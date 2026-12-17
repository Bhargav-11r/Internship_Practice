package com.dakshabhi.day4;

import java.util.Scanner;
class ArrayAndMethods {

	public int[] acceptArray(int n) {
		Scanner sc = new Scanner(System.in);
		int[] array = new int[n];
		System.out.println("Enter elements of array:");
		for (int i = 0; i < n; i++) {

			System.out.println("At position: " + i);
			int num = sc.nextInt();
			array[i] = num;
		}
		return array;
	}

	public void secondLargest(int n, int[] array) {

		int temp = array[0];
		int largest = array[0];
		for (int i = 0; i < n; i++) {
			if (array[i] > largest) {
				temp = largest;
				largest = array[i];
			}
		}
		System.out.println("largest is :" + largest);
		System.out.println("Second largest element :" + temp);

	}

	public void removeDuplicate(int n, int[] array) {
		for (int i = 0; i < n; i++) {
			boolean duplicate = false;
			for (int j = 0; j < i; j++) {

				if (array[i] == array[j]) {
					duplicate = true;

					break;
				}
			}
			if (!duplicate) {
				System.out.print(array[i] + " ");
			}
		}
	}

}


public class ArraysAndMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		ArrayAndMethods sle = new ArrayAndMethods();
		System.out.println("Enter the size of the array : ");
		int size = sc.nextInt();
		int[] arr = sle.acceptArray(size);

		sle.secondLargest(size, arr);
		sle.removeDuplicate(size, arr);

	}

}
