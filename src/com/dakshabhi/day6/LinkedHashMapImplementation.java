package com.dakshabhi.day6;

import java.util.LinkedHashMap;
import java.util.Map;

public final class LinkedHashMapImplementation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer,String> ageAndName = new LinkedHashMap<>();
		ageAndName.put(19,"Bhargav");
		ageAndName.put(22,"Riya");
		ageAndName.put(20,"Suraj");
		ageAndName.put(21,"Vivek");
		System.out.println(ageAndName);
		// When using get() method refer to the key 
		System.out.println("Person with age 19 :"+ageAndName.get(19));
		System.out.println("Does the map contains age 22 ?: "+(ageAndName.containsKey(22)?"YES":"NO"));
		// Refer to the key when using remove() method 
		ageAndName.remove(21); 
		System.out.println(ageAndName);
		System.out.println("All the remaining keys are : "+ageAndName.keySet());
		ageAndName.clear();
		System.out.println("After clearing everything- \nthe remaining keys are : "+ageAndName.keySet());
		

	}

}
