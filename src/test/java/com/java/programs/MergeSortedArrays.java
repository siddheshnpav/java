
package com.java.programs;
import java.util.Arrays;

public class MergeSortedArrays {
    public static void main(String[] args) {
        int[] array1 = {1, 3, 5, 7};
        int[] array2 = {2, 4, 6, 8};
        
        int[] mergedArray = mergeArrays(array1, array2);
        System.out.println("Merged Array: " + Arrays.toString(mergedArray));
    }
    
    public static int[] mergeArrays(int[] array1, int[] array2) {
        int length1 = array1.length;
        int length2 = array2.length;
        int[] mergedArray = new int[length1 + length2];
        
        int i = 0, j = 0, k = 0;
        
        // Merge elements until one array is exhausted
        while (i < length1 && j < length2) {
            if (array1[i] <= array2[j]) {
                mergedArray[k++] = array1[i++];
            } else {
                mergedArray[k++] = array2[j++];
            }
        }
        
        // Add remaining elements from array1
        while (i < length1) {
            mergedArray[k++] = array1[i++];
        }
        
        // Add remaining elements from array2
        while (j < length2) {
            mergedArray[k++] = array2[j++];
        }
        
        return mergedArray;

        
    }
}
