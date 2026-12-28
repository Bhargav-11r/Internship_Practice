package com.dakshabhi.day7;

import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesByHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

        List<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Amit");
        names.add("Rahul");
        names.add("Neha");
        names.add("Amit");

        Set<String> uniqueNames = new HashSet<>(names);

//        for (String name : names) {
//
//            if (!uniqueNames.contains(name)) {
//
//                uniqueNames.add(name);
//            }
//        }

        System.out.println(uniqueNames);

	}

}
