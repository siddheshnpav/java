package com.java.programs;

import java.util.Arrays;

public class ShiftAllZeros {

    public static void main(String[] args) {

        int[] array = { 0, 2, 3, 0, 5, 0, 7, 9, 1, 0, 20 };

        int arrayShift[] = new int[array.length];

        int k = 0;

        for (int i = 0; i < array.length; i++) {

            if (array[i] != 0) {

                arrayShift[k++] = array[i];

            }
        }

        while (k < arrayShift.length) {
            arrayShift[k++] = 0;
        }

        System.out.println(Arrays.toString(arrayShift));

        shiftAllZerostoBeginging();

    }

    static void shiftAllZerostoBeginging() {

        int[] array = { 0, 2, 3, 0, 5, 0, 7, 9, 1, 0, 20 };
        int[] arrayShift = new int[array.length];

        int k = array.length - 1;

        // Place non-zero elements at the end
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] != 0) {
                arrayShift[k--] = array[i];
            }
        }

        // Fill the remaining start indices with zeros
        while (k >= 0) {
            arrayShift[k--] = 0;
        }

        System.out.println(Arrays.toString(arrayShift));
    }
}
