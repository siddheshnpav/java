package com.java.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JavaStreams {

    public static void main(String[] args) {
        
        List<String> names = Arrays.asList("Siddhesh","Shree","Nidhi");

        List<String> filternames = names.stream().filter(name->name.startsWith("S"))
        .map(String::toUpperCase)
        .collect(Collectors.toList());


        System.out.println(filternames);
    }

}
