package com.java.programs;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class TreeSetIteratorExample {
     public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");

        Iterator<String> iterator = set.iterator();

        while (iterator.hasNext()) {
            
           String element = iterator.next();
           System.out.println(element);
        }


         //linkedhashset

         LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();

         linkedHashSet.add("Siddhesh");
         linkedHashSet.add("nik");
         //linkedHashSet.add("Siddhesh");
         linkedHashSet.add("Shree");

         System.out.println(linkedHashSet.toString());
         Iterator<String> iterator2 = linkedHashSet.iterator();

         while (iterator2.hasNext()) {

           // string el = iterator2.hasNext();

            System.err.println(iterator2.next());
            
         }

   

    }

   
    
}
