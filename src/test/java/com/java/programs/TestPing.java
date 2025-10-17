package com.java.programs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.Paths;
import org.testng.annotations.Test;

public class TestPing {

    static String url = "api.ipify.org";
    static String ipFile ="C:/zv/ip.txt";

    @Test
    void ping() throws IOException {

       

        String command = "ping "+url+" -n 1 | findstr /i \"reply from\"";

        try {
            
            ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", command);
            Process process = processBuilder.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n"); // Store output in a variable
            }
            reader.close();

         
            String commandOutput = output.toString();
           
            String[] ip = commandOutput.split(":");
            System.out.println("Command Output:\n" + commandOutput);
            String formatedOutput = ip[0].substring(11);
            System.out.println("IP found on Web : "+formatedOutput);

            if(checkIpFromTextFile(formatedOutput)){

                    System.out.println("Ip is changed , writing new ip in text file");
                    writeIpInTextFile(formatedOutput);

            }
          


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

     public static boolean checkIpFromTextFile(String ip) throws IOException {
        Path path = Paths.get(ipFile);

        if (!Files.exists(path)) {
            System.out.println("File does not exist assuming new IP.");
            return true; 
        }

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String previousIp = br.readLine(); 

            System.out.println("IP found in text file : "+previousIp);

            if (ip.equals(previousIp)) {
                System.out.println("IP is not changed.");
                return false;
            }
        }
        
        System.out.println("checkIpFromTextFile()-- IP is changed.");
        return true;

    }

     void writeIpInTextFile(String ip) {
        Path path = Path.of(ipFile); 
        try {
            Files.write(path, ip.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("IP address written successfully.");
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

}
