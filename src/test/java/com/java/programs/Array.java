package com.java.programs;
public class Array {

    public static void main(String[] args) {
        
        int arr[]={6,8,11,6,7,18};

        int sum=17;

        for(int i=0;i<arr.length;i++){

            for(int j=i+1;j<arr.length;j++){

                if(arr[i]+arr[j]==sum){
                    System.out.println(arr[i]);
                    System.out.println(arr[j]);
                    break;
                }

               
            }


        }
    }
    
}
