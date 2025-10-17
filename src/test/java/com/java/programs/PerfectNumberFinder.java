package com.java.programs;
public class PerfectNumberFinder {
    public static void main(String[] args) {
        int n = 121; // Example input: Find the 2nd perfect number
        int count = 0;
        int num = 0;

        while (count < n) {
            num++; // Increment the number
            if (digitSum(num) == 10) {
                count++; // Increment count if it's a perfect number
            }
        }

        System.out.println("The " + n + "-th perfect number is: " + num);
    }

    // Helper method to calculate the sum of digits of a number
    private static int digitSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum = sum + number % 10; // Add the last digit
            number = number / 10;       // Remove the last digit
        }
        return sum;
    }
}
