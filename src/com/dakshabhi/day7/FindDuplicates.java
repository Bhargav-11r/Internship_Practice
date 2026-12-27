package com.dakshabhi.day7;

import java.util.*;

public class FindDuplicates {
    public static void main(String[] args) {

        List<Integer> numbers =
            Arrays.asList(10, 20, 30, 20, 40, 10);

        for (int num : numbers) {

            if (Collections.frequency(numbers, num) > 1) {

                System.out.println(num);
            }
        }
    }
}