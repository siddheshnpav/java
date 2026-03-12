package com.java.programs;

public class CheckPCName {

    static boolean isLABWVRTpc() {

        String PCName = System.getenv("COMPUTERNAME");

        System.out.println("Current PCName is : " + PCName);

        try {
            if (PCName != null && !PCName.isBlank()) {

                if (PCName.toUpperCase().trim().startsWith("LABWV")) {

                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }

        return false;
    }

    public static void main(String[] args) {

        boolean isLABWVRTpc = isLABWVRTpc();

        System.out.println(isLABWVRTpc);

        if (isLABWVRTpc) {

            System.out.println("This is a LABWVR PC");
        } else {

            System.out.println("This is not a LABWVR PC");
        }
    }

}
