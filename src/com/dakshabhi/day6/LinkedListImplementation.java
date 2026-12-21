package com.dakshabhi.day6;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedListImplementation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<String> linkedList = new LinkedList<String>();
		linkedList.add("Bhargav");
		linkedList.add("Kushal");
		linkedList.add("Suraj");
		linkedList.add("Riya");
		System.out.println("LinkedList displayed using thr for each loop :");
		for( String name : linkedList) {
			System.out.println(name);
		}
		System.out.println("LinkedList displayed without using for each loop :\n"+linkedList);
		System.out.println("Removing from the front :");
		linkedList.removeFirst();
		System.out.println(linkedList);
		System.out.println("Removing from the end :");
		linkedList.removeLast();
		System.out.println(linkedList);
		System.out.println("Adding at the start :");
		linkedList.addFirst("Bhargavv");
		System.out.println(linkedList);
		System.out.println("Adding at the end :");
		linkedList.addLast("Riyaa");
		System.out.println(linkedList);
		System.out.println("Getting the first element :"+linkedList.getFirst());
		System.out.println("Getting the last element :"+linkedList.getLast());
		Collections.sort(linkedList);
		System.out.println("Sorting the LinkedList: "+ linkedList);
		
	}

}
