package com.java.programs;

import java.util.HashMap;
import java.util.Map;

public class HelloWorld {

    public static void main(String[] args) {

        String str = "hello my name world hello world";

        Map<String, Integer> map = new HashMap<String, Integer>();

        String words[] = str.split(" ");

        for (String s : words) {

            if (map.containsKey(s)) {

                map.put(s, map.get(s) + 1);
            } else {

                map.put(s, 1);
            }

        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + "------" + entry.getValue());

            }

        }
    }

}
