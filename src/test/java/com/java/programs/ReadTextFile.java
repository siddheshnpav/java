package com.java.programs;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class ReadTextFile {

    public static void main(String[] args) throws Exception {

        File file = new File("C:\\zv\\ZvOnlin.log");

        Set<String> set = new HashSet<String>();

        FileReader reader = new FileReader(file);

        BufferedReader bufferedReader = new BufferedReader(reader);

        String line;
        while ((line = bufferedReader.readLine()) != null) {

            if (!line.isEmpty()) {
              //  System.out.println(line);
                set.add(line);
            }
        }

        //System.out.println(reader.read());

        bufferedReader.close();
        reader.close();

        Iterator<String> itr = set.iterator();

        while (itr.hasNext()) {

            System.out.println(itr.next());
            
        }
    }

}
