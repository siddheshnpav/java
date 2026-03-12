package com.java.programs;

public class ValidateDate {

    public static void main(String[] args) {

        String date = "29/02/2099";

        ValidateDate validateDate = new ValidateDate();

        boolean sttatus = validateDate.validateDateFormat(date);

        System.out.println(sttatus);

    }

    boolean validateDateFormat(String date) {

        String validDate = date;

        if (validDate.length() != 10 || validDate.charAt(2) != '/' || validDate.charAt(5) != '/') {

            System.out.println("Invalid Date Format");
            return false;
        }

        int day = Integer.parseInt(validDate.substring(0, 2));
        int month = Integer.parseInt(validDate.substring(3, 5));
        int year = Integer.parseInt(validDate.substring(6, 10));

        if (day > 31 || month > 12 || year < 1900 || year > 2100 || day < 1 || month < 1) {

            return false;

        }

        return true;

    }

}
