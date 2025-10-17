package com.java.programs;

import java.util.Map;

public class reverseSent {

    public static void main(String[] args) {

        String str = "my name is siddhesh";
        StringBuilder rev = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {

            rev.append(str.charAt(i));

        }

        StringBuffer sb = new StringBuffer(str);

        System.out.println(sb.reverse());

        System.out.println(rev);

        for (String str2 : str.split(" ")) {

            System.out.println(str2 + "----" + str2.length());
        }

        removeSpace(str);

        reversewithorder(str);
    }

    public static void removeSpace(String str) {

        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) != ' ') {
                sb.append(str.charAt(i));

            }

        }

        System.out.println(sb.toString());

    }

    public static void reversewithorder(String str) {

        String[] words = str.split("\\s");

        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.setLength(0); // Clear the StringBuilder for the new word
            for (int i = word.length() - 1; i >= 0; i--) {
                sb.append(word.charAt(i));
            }
            System.out.print(sb.toString() + " ");
        }


    }
}