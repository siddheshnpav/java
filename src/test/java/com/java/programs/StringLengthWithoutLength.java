package com.java.programs;

public class StringLengthWithoutLength {
    public static void main(String[] args) {
        String str = "Hello, World!";
        int count = 0;

        try {
            while (true) {
                str.charAt(count); // Access each character by index
                count++; // Increment the count
            }
        } catch (IndexOutOfBoundsException e) {
            // Exception will occur when index is out of bounds
            System.out.println("Length of the string: " + count);
        }

        count =  0;

        for(char c : str.toCharArray()){

            count++;
        }

        System.out.println("Length is : "+count);
    }
}

