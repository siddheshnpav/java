package com.java.programs;

public class SwapString {

    public static void main(String[] args) {
        
        String str1 = "Siddhesh";
        String str2 = "Madgaonkar";

        System.out.println("Before Swapping : "+str1+"---"+str2);

        System.out.println(str1.length());
        System.out.println(str2.length());

        str1 = str1+str2;

        System.out.println(str1.length());

        str2 = str1.substring(0,str1.length()-str2.length());

        System.out.println(str2.length());

        str1 = str1.substring(str2.length());

        System.out.println(str1.length());

        System.out.println("After Swapping : "+str1+"---"+str2);

        System.out.println(str1.length());
        System.out.println(str2.length());
    }
    
}
