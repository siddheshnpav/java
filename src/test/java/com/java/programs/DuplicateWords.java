package com.java.programs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DuplicateWords {

    public static void main(String[] args) {

        String str = "i love my india i am from india love very much";

        String words[] = str.split(" ");

        int count;

        System.out.println("using forloop-----------------");

        for (int i = 0; i < words.length; i++) {
            count = 1;

            for (int j = i + 1; j < words.length; j++) {

                if (words[i].equals(words[j])) {

                    count++;
                   // words[j] = "0";
                }

            }

            if (count > 1 && words[i] != "0") {

                System.out.println(words[i]);
            }
        }

        //using set

        System.out.println("using set--------------");

        Set<String> uniqueWords = new HashSet<>();
        Set<String> repeatedWords = new HashSet<>();
        
        for (String word : words) {
            if (!uniqueWords.add(word)) {
                repeatedWords.add(word);
            }
        }
        System.out.println("Repeated words: " + repeatedWords);

        //using hashmap

        Map<String,Integer> map = new HashMap<String,Integer>();

        for(String word:words){
            if(map.containsKey(word)){

                map.put(word, map.getOrDefault(word, 0)+1);
                //map.put(word, map.get(word)+1);

            }else{

                map.put(word, 1);
            }


        }

        System.out.println("using hashmap----------------");
        for(Map.Entry<String,Integer> entry : map.entrySet()){

            if(entry.getValue()>1){
                

                System.out.println(entry.getKey());


            }
        }

        System.out.println("using keyset----------------");

        for(String s : map.keySet()){
            if(map.get(s)>1){

                System.out.println(s);
            }

        }
        //reverse words keeping its postion
        StringBuffer stringBuffer = new StringBuffer();
        for(String word : words){

            String rev ="";


            for(int i=word.length()-1;i>=0;i--){

                rev = rev + word.charAt(i);

                stringBuffer.append(word.charAt(i));

            
            }

            System.out.print(rev+" ");

           
        }
        
       
        
        
    }

}
