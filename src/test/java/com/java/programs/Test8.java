package com.java.programs;

public class Test8 {

    static void checkNPAVKey(String key) {

        String os = System.getProperty("os.name");

        // String os = "Windows server 2025";

        System.out.println("Given key is : " + key);
        System.out.println("OS name is : " + os);

        String keytocheck = key.toUpperCase().trim();

        if ((!keytocheck.isEmpty() || keytocheck != null)) {

            if (keytocheck.startsWith("S-") || keytocheck.startsWith("T-") || keytocheck.contains("-AC")) {

                if (os.toLowerCase().contains("server")) {

                    System.out.println("Pantagent conditions satisfied");
                } else {

                    System.out.println("Key matched but os is not server");
                }

            } else {

                System.out.println("Key not matching specified criteria");
            }

        }

    }

    public static void main(String[] args) {

        checkNPAVKey("E-BC9BE7B551");
    }

}
