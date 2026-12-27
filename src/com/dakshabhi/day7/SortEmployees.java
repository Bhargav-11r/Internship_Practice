package com.dakshabhi.day7;

import java.util.*;

class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class SortEmployees {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Rahul", 30000));
        employees.add(new Employee("Amit", 50000));
        employees.add(new Employee("Neha", 40000));

        // Sort employees by salary in ascending order
        employees.sort((e1, e2) ->
            Double.compare(e1.salary, e2.salary));

        for (Employee e : employees) {
            System.out.println(e.name + " - " + e.salary);
        }
    }
}