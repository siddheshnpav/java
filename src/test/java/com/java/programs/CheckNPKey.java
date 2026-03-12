package com.java.programs;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CheckNPKey {


    static void checkNPAVKey() throws FileNotFoundException, IOException{

        String filePath = "C:\\ProgramData\\Net Protector\\NPEdition.ini";

        Map<String, String> values = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();

                // Skip empty lines or section headers like [Edition]
                if (line.isEmpty() || line.startsWith("[")) {
                    continue;
                }

                // Split at the first '=' only
                int idx = line.indexOf('=');
                if (idx > 0) {
                    String key = line.substring(0, idx).trim();
                    String val = line.substring(idx + 1).trim();
                    values.put(key, val);
                }
            }
        }

        // Example output
        System.out.println("Edition       = " + values.get("Edition"));
        System.out.println("EDITION_ID    = " + values.get("EDITION_ID"));
        System.out.println("Key           = " + values.get("Key"));
        System.out.println("UnlockCodeE   = " + values.get("UnlockCodeE"));
    
    }

    public static void main(String[] args) throws FileNotFoundException, IOException {
        
        checkNPAVKey();
    }
}

