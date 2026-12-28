package com.dakshabhi.day7;

import java.util.*;
import java.util.HashMap;


public class FindByDepartment {
    public static void main(String[] args) {
    	Map<String,String> employee = new HashMap<>();

     //   List<Employeee> employees = new ArrayList<>();

        employee.put("Rahul", "IT");
        employee.put("Amit", "HR");
        employee.put("Neha", "IT");
        employee.put("Priya", "Finance");

        String searchDepartment = "IT";

       for (Map.Entry<String,String> e : employee.entrySet()) {

            if (e.getValue().equals(searchDepartment)) {

                System.out.println(e);
            }
        }
    }
}