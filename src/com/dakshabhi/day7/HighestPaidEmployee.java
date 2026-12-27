package com.dakshabhi.day7;

import java.util.*;

class Employeeee {

    String name;
    double salary;

    Employeeee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class HighestPaidEmployee {
    public static void main(String[] args) {

        List<Employeeee> employees = new ArrayList<>();

        employees.add(new Employeeee("Rahul", 30000));
        employees.add(new Employeeee("Amit", 50000));
        employees.add(new Employeeee("Neha", 40000));

        Employeeee highest = employees.get(0);

        for (Employeeee e : employees) {

            if (e.salary > highest.salary) {
                highest = e;
            }
        }

        System.out.println("Highest Paid Employee: " + highest.name);
        System.out.println("Salary: " + highest.salary);
    }
}