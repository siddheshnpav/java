package com.java.programs;
import java.util.HashMap;
import java.util.Map;

public class HashMapEg {

    public static void main(String[] args) {
        
        Map<String,String> map = new HashMap<String,String>();

        map.put("Siddhesh", "Madgaonkar");
        map.put("Siddhesh", "Siddhesh2");

        for(Map.Entry<String,String> entry:map.entrySet()){

            if(entry.getKey().equals(entry.getValue())){

                System.out.println(entry.getKey()+"----"+entry.getValue());
            }
        }

        System.out.println("---Using forEach");
        map.forEach((key,value)-> System.out.println(key +"-->"+value));

        System.out.println("---Using KeySet()");
        for(String key : map.keySet()){

            System.out.println(key);
            System.out.println(map.get(key));
        }
    }
    
}
