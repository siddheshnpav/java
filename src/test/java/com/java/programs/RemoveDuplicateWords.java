package com.java.programs;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateWords {

    public static void main(String[] args) {

        String str = "Siddhesh siddhesh Siddhesh is my name";

        Set<String> set = new HashSet<>();

        StringBuffer sb = new StringBuffer();

        for (String s : str.toLowerCase().split(" ")) {

            if (set.add(s)) {

                sb.append(s).append(" ");
            }

        }

        System.out.println(sb.toString());

        

    }

}
