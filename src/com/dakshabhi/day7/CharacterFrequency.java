package com.dakshabhi.day7;

import java.util.*;

public class CharacterFrequency {
    public static void main(String[] args) {

        String str = "programming";

        Map<Character, Integer> frequency = new LinkedHashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (frequency.containsKey(ch)) {

                frequency.put(ch, frequency.get(ch) + 1);

            } else {

                frequency.put(ch, 1);
            }
        }

        System.out.println(frequency);
    }
}