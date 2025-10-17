package com.java.programs;

import org.testng.annotations.Test;

public class PalindromNumber {

    int n =121;

    



    @Test
   void testPalindrom(){

    System.out.println(isPalindrom(n));

    }


    boolean isPalindrom(int num){
        int reversedNumber =0;
        int original = num;
        int digit=0;

        while (num!=0) {

            digit = num %10;
            reversedNumber = reversedNumber*10+digit;
            num = num/10;
            
        }

        return original==reversedNumber;


    }

}
