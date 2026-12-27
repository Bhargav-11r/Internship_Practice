package com.dakshabhi.day7;

import java.util.*;

class Employeee {

    String name;
    String department;

    Employeee(String name, String department) {
        this.name = name;
        this.department = department;
    }
}

public class FindByDepartment {
    public static void main(String[] args) {

        List<Employeee> employees = new ArrayList<>();

        employees.add(new Employeee("Rahul", "IT"));
        employees.add(new Employeee("Amit", "HR"));
        employees.add(new Employeee("Neha", "IT"));
        employees.add(new Employeee("Priya", "Finance"));

        String searchDepartment = "IT";

        for (Employeee e : employees) {

            if (e.department.equalsIgnoreCase(searchDepartment)) {

                System.out.println(e.name);
            }
        }
    }
}