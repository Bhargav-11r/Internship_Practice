package com.dakshabhi.day6;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListImplementation {
	
/* 
 * Implementation of ArrayList<> methods:
 * add(),get(),set(),remove(),clear(), and also traversing using for each loop
 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> arrayList = new ArrayList<>();
		arrayList.add(10);
		arrayList.add(50);
		arrayList.add(40);
		arrayList.add(15);
		System.out.println("Original ArrayList is :"+arrayList);
		arrayList.remove(0);
		System.out.println("ArrayList after removing the first element :"+arrayList);
		arrayList.set(0, 10);
		System.out.println("ArrayList after updating the first element:"+arrayList);
		System.out.println("Value at index 2 :"+arrayList.get(2));
		System.out.println("Array size :"+arrayList.size());
		
		System.out.println("traversing through an ArrayList :");
		for(int arr : arrayList) {
			System.out.println(arr);	
		}
		Collections.sort(arrayList);
		System.out.println("ArrayList after sorting :"+arrayList);
		arrayList.clear();
		System.out.println("ArrayList after clearing everything :"+arrayList);

	}

}
