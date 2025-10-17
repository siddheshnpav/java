package com.java.programs;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateTime {

    public static void main(String[] args) throws InterruptedException {

        // String datetime = dateTime.format(formatter);

        int n = 200;

        while (true) {
            LocalDateTime dateTime = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss",Locale.ENGLISH);
            String datetime = dateTime.format(formatter);
            System.out.println(datetime);
           // n--;

            Thread.sleep(1000);
        }

    }

}
