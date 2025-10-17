package com.java.programs;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Scratch {
    
    public static void main(String[] args) throws Exception {
        
        ArrayList<String> arrayList = new ArrayList<>();

        System.out.println(arrayList.size());

        // List<Integer> list = new ArrayList<>();

        // System.out.println(list.size());

        // System.out.println(list.iterator());
        ArrayList<Integer> list = new ArrayList<>();
        
        // Add some elements to the list
        for (int i = 0; i < 5; i++) {
            list.add(i);
        }
        
        // Use reflection to get the capacity
        Field field = ArrayList.class.getDeclaredField("elementData");
        field.setAccessible(true);
        Object[] elementData = (Object[]) field.get(list);
        
        System.out.println("Current capacity of ArrayList: " + elementData.length);
        System.out.println("Current size of ArrayList: " + list.size());

    }
}
