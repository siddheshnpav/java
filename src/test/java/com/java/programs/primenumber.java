package com.java.programs;

public class primenumber {

    public static void main(String[] args) {

        int n = 11;

        primenumber primenumber = new primenumber();

        System.out.println(primenumber.isPrimeNumber(n));

    }

    boolean isPrimeNumber(int n) {

        if (n < 2) {

            return false;
        }

        for (int i = 2; i <=Math.sqrt(n) ; i++) { 

            if (n % i == 0) {

                return false;
            }

        }

        return true;

    }

}
