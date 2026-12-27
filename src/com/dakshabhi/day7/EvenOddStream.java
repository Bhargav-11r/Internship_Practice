package com.dakshabhi.day7;

import java.util.*;

import java.util.*;

public class EvenOddStream {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        System.out.println("Even numbers:");

        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(System.out::println);

        System.out.println("Odd numbers:");

        numbers.stream()
               .filter(n -> n % 2 != 0)
               .forEach(System.out::println);
    }
}