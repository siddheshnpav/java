package com.java.programs;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class metadefendertest {

    private String base_url = "http://np2178.mallab.net/v4/hash/";

    private String sha256 = "e7878f8ee6460f6285a6c249135a2c9b62af19ca4603dbe3efc910c4b4df2707";

    private String apikey = "f9893bcd9501446f89e5b124fa6fb45f";

    @Test(priority = 3)
    void testApi() {

        Response response = given().header("apikey", apikey).pathParam("sha256", sha256).when()
                .get(base_url + "{sha256}").then().extract().response();

        // System.out.println(response.asPrettyString());

        // System.out.println(response.getHeaders());

        String XRateLimitResetIn = response.getHeader("X-RateLimit-Reset-In");

        System.out.println(XRateLimitResetIn);

        // String XRateLimitResetInSeconds=XRateLimitResetIn.substring(0,
        // XRateLimitResetIn.length()-1);
        String XRateLimitResetInSeconds = XRateLimitResetIn.replaceAll("[^0-9]", "").trim();

        int totalSeconds = Integer.parseInt(XRateLimitResetInSeconds);

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        if(hours!=0){
            System.out.println(hours + " Hours " + minutes + " Minutes " + seconds + " Seconds");

        }else{

             System.out.println(minutes + " Minutes " + seconds + " Seconds");
        }

        

    }
}