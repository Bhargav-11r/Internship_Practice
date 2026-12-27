package com.dakshabhi.day7;

import java.util.*;

public class SecondHighest {
    public static void main(String[] args) {

        List<Integer> numbers =
            Arrays.asList(10, 50, 30, 80, 60, 80);

        numbers = new ArrayList<>(new HashSet<>(numbers));

        Collections.sort(numbers, Collections.reverseOrder());

        if (numbers.size() >= 2) {
            System.out.println("Second highest: " + numbers.get(1));
        }
        else {
            System.out.println("Second highest number not available");
        }
    }
}