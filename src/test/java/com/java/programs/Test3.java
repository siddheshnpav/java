package com.java.programs;
import java.util.ArrayList;

public class Test3 {

    public static void main(String[] args) {
        
        int a = 7868;

        String str = String.valueOf(a);

        char[] c = str.toCharArray();

       for(char ch :c){

            int a1 = Integer.parseInt(String.valueOf(ch));
            System.out.print(a1+1);
       }
        
    }
    
}
