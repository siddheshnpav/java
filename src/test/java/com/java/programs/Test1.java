package com.java.programs;

import java.util.Properties;

import org.testng.annotations.Test;

public class Test1 {

    @Test
    public void doLogin(){

        System.out.println("Hello");
        System.out.println(9.0/0.0);

        String os = System.getProperty("os.name");

        System.out.println(os);

        System.out.println(System.getProperty("os.version"));

        Properties props = System.getProperties();
        props.forEach((key, value) -> System.out.println(key + ": " + value));
    }
    
}
