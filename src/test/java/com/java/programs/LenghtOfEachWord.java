package com.java.programs;

import java.util.HashMap;

public class LenghtOfEachWord {

    public static void main(String[] args) {
        
        String str = "my name is siddhesh";

        HashMap<String,Integer> map = new HashMap<>();

        for(String s : str.split("\\s")){


            map.put(s, s.length());

        }

        System.out.println(map.toString());

    }

}
