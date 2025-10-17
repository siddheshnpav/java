package com.java.programs;

import java.util.HashMap;
import java.util.Map;

public class Test2 {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<String, Integer>();

        map.put("Siddhesh", 1);
        map.put("Shree", 2);
        map.put("Shree", 3);

        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            // System.out.println(entry.getKey()+"---------"+entry.getValue());

            // System.out.println(map.toString());
        }

        /*
         * for(String s : map.keySet()){
         * 
         * System.out.println(s);
         * System.out.println(map.get(s));
         * }
         */

        String response = "#NPAV-OK#db_id=10163#leaseDate=17/09/2025#retryCount=20#actualExpiryDate=12/06/2027#serverside_token=GTT23243#epsEdition=14#todaysDate=10/09/2025";
        Map<String, String> map2 = new HashMap<>();

        for (String str : response.split("#")) {
            if (str.contains("=")) {
                String[] str2 = str.split("=", 2); // limit to 2 parts in case value contains '='
                map2.put(str2[0], str2[1]);
            } else if (!str.isEmpty()) {
                map2.put(str, ""); // or handle it differently if needed
            }
        }

        System.out.println(map2.get("db_id"));

    }
}
