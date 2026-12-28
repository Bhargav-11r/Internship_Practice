package com.dakshabhi.day7;

//import java.util.*;
import java.util.Map;
import java.util.HashMap;

public class FilterEmployeeByStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Double,String> employee = new HashMap<>();
		employee.put(20000d, "Vikas");
		employee.put(25000d, "Pranav");
		employee.put(30000d, "Prathamesh");
		employee.put(35000d, "Pratap");
		employee.put(40000d, "Vijay");
		employee.put(45000d, "Naresh");
		
		System.out.println("Filtering employee based on their salaries using Stream()\n");
		employee.entrySet()
				.stream()
				.filter(e -> e.getKey()>30000)
				
				//Using Method REference
				//.forEach(System.out::println);
				
				//Using Lambda Expression
				.forEach(e -> System.out.println(e.getValue()+" - "+e.getKey()));

	}

}
