package com.java.programs;

import java.util.Scanner;

public class HappyNumber {

    // Function to calculate the sum of squares of digits
    public static int digitSquareSum(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit;
            num /= 10;
        }
        return sum;
    }

    // Function to check if a number is happy
    public static boolean isHappyNumber(int num) {
        while (num != 1 && num != 4) {  // 4 is a known cycle for unhappy numbers
            num = digitSquareSum(num);
        }
        return num == 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to check if it's a Happy Number: ");
        int number = scanner.nextInt();

        if (isHappyNumber(number)) {
            System.out.println(number + " is a Happy Number!");
        } else {
            System.out.println(number + " is not a Happy Number.");
        }

        scanner.close();
    }
}
