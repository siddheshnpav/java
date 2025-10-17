package com.java.programs;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ReadTextFile {

    public static void main(String[] args) throws Exception {

        File file = new File("C:\\zv\\ZvOnlin.log");

        FileReader reader = new FileReader(file);

        BufferedReader bufferedReader = new BufferedReader(reader);

        String line;
        while ((line = bufferedReader.readLine()) != null) {

            if (!line.isEmpty()) {
                System.out.println(line);
            }
        }

        //System.out.println(reader.read());

        bufferedReader.close();
        reader.close();
    }

}
