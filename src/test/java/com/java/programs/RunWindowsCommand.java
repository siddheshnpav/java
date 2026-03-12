package com.java.programs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RunWindowsCommand {

    public static void main(String[] args) throws IOException {
        

        Process process = Runtime.getRuntime().exec("cmd.exe /c tasklist");

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

        String line;

        while((line=reader.readLine())!=null){

            System.out.println(line.replaceAll(",", ""));
        }



    }

}
