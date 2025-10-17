package com.java.programs;

import java.util.Arrays;

public class RotateArray {
    
    public static void main(String[] args) {
        
        int array[] = {10,20,30,40,50,60};
        int RotateArray[] = new int[array.length];

        int k =3;
        

        for(int i=0;i<array.length;i++){

            RotateArray[i]=array[(k+i)%array.length];
            //  RotateArray[i] = array[k+i];
        }

        System.out.println(Arrays.toString(RotateArray));
    }
}
