package com.dakshabhi.day7;

import java.util.*;

public class RemoveDuplicateNames {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Amit");
        names.add("Rahul");
        names.add("Neha");
        names.add("Amit");

        List<String> uniqueNames = new ArrayList<>();

        for (String name : names) {

            if (!uniqueNames.contains(name)) {

                uniqueNames.add(name);
            }
        }

        System.out.println(uniqueNames);
    }
}