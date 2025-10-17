package com.java.programs;

public class sumofInteger10 {

    public static void main(String[] args) {

        int n = 6;

        int sum = 10;

        int i = 0;

        while (true) {

            if (n + i == sum) {

                System.out.println(i);
                System.out.println("Perfect number is : "+n+i);
                break;
            }
            i++;

        }

    

    }

}
