package com.java.programs;

import java.util.HashMap;
import java.util.Map;

public class OccurrenceOfChars {

    public static void main(String[] args) {

        String str = "Siddhesh";

        Map<Character, Integer> map = new HashMap<Character, Integer>();

        for (char c : str.toLowerCase().toCharArray()) {

            if (map.containsKey(c)) {

                map.put(c, map.getOrDefault(c, 0) + 1);
            }

            else {

                map.put(c, 1);
            }

        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            System.out.println(entry.getKey() + "---" + entry.getValue());
        }

        System.out.println("--------------------------------");

        String str2 = "India is my country i love my India";

        Map<String, Integer> hMap = new HashMap<String, Integer>();

        String words[] = str2.split(" ");

        for (String word : words) {

            if (hMap.containsKey(word)) {

                hMap.put(word, hMap.get(word) + 1);
            } else {

                hMap.put(word, 1);
            }
        }

        for (Map.Entry<String, Integer> hEntry : hMap.entrySet()) {

            System.out.println(hEntry.getKey() + "-----" + hEntry.getValue());
        }

        System.out.println("-----------------------------------");

        for (String s : hMap.keySet()) {

            System.out.println(s + "---" + hMap.get(s));
        }
    }
}
