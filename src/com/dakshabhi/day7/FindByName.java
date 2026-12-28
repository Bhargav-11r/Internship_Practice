package com.dakshabhi.day7;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class FindByName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Map<String,String> employee = new HashMap<>();

	        employee.put("Rahul", "IT");
	        employee.put("Amit", "HR");
	        employee.put("Neha", "IT");
	        employee.put("Priya", "Finance");
	        System.out.println("Enter name of the Employee to search :");

	        String searchEmployee = sc.nextLine();

	       for (Map.Entry<String,String> e : employee.entrySet()) {

	            if (e.getKey().equalsIgnoreCase(searchEmployee)) {

	                System.out.println(e);
	            }
	            else {
	            	System.out.println("Employee not present");
	            }
	        }

	}

}
