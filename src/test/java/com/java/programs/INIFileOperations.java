package com.java.programs;

import java.io.File;

import org.ini4j.Profile;
import org.ini4j.Wini;

public class INIFileOperations {

    public static void main(String[] args) throws Exception {
        Wini ini = new Wini(new File("C:\\ProgramData\\Net Protector\\UpdSet.ini"));
        String spyDbDate = ini.get("STATUS", "SpyDBDate");
        // int port = ini.get("database", "port", int.class);
        System.out.println("SpyDBDate: " + spyDbDate);
        // System.out.println("Port: " + port);

        // ini.put("STATUS", "Name","Siddhesh");
        // ini.store();

        for (String sectionName : ini.keySet()) {
            Profile.Section section = ini.get(sectionName);
            for (String key : section.keySet()) {
                System.out.println(sectionName + " -> " + key + " = " + section.get(key));
            }
        }

    }
}
