package com.dakshabhi.day6;

import java.util.HashSet;
import java.util.Set;

public class HashSetImplementation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> cars = new HashSet<>();
		cars.add("Nano");
		cars.add("Mercedes");
		cars.add("Jaguar");
		System.out.println(cars);
		System.out.println("Does cars contains \"Nano\" :" + cars.contains("Nano"));
		System.out.println("Size of the cars is :" + cars.size());
		cars.remove("Nano");
		System.out.println("Hash set after removeing \"Nano\" : " + cars);
		System.out.println("Size of the cars : " + cars.size());
		cars.clear();
		System.out.println("Cars after using clearing everything :" +cars);

	}

}
