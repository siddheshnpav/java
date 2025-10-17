package com.java.programs;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BufferWritter {

    public static void main(String[] args) throws IOException {
        
        BufferedWriter br = new BufferedWriter(new FileWriter("c:\\zv\\test.log",true));

        br.write("Siddhesh");

        br.newLine();

        br.close();


        try (BufferedWriter br1 = new BufferedWriter(new FileWriter("C:\\zv1\\test1.log"));) {
            
            br1.write("Test1");
        } catch (Exception e) {
            System.out.println("error");
            System.out.println(e.getMessage());
        }

    }

}
