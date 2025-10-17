package com.java.programs;

public class MissingNumFromArray {


    public static void main(String[] args) {
        
        int [] array={1,2,3,4,5,6,8};

        int sum =0;
        int sum1=0;

        for(int i : array){

            sum+=i;
        }

        int lastEle=array[array.length-1];

        for(int i=array[0];i<=lastEle;i++){

            sum1+=i;
        }

        int MissingNumFromArray = sum1-sum;

        System.out.println(MissingNumFromArray);

    }

}
