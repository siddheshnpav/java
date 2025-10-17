package com.java.restAssured.demoKeyGenerator;

import static io.restassured.RestAssured.*;

import java.util.regex.Pattern;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DemoKeyGen {

    @BeforeTest
    void setup() {

        baseURI = "https://activation.indiaantivirus.com/"; // acwebkey2/default.aspx
    }

    @Test
    void generateDemoKey() {

        String ACCESS_TOKEN = "demo5a56j3n1d74a4654a6fadsfdfv46d5f47w8ykey";

        Response response = given()
                .contentType(ContentType.TEXT)
                .queryParam("d", ACCESS_TOKEN)
                .when()
                .get("/acwebkey2/default.aspx")
                .then()
                .extract().response();

        String demokey = response.htmlPath().getString("html.body");

        // String extractedDemoKey = demokey.replace("#", "").replace("SUCCESS",
        // "").replace(",", "");

        String extractedDemoKey = sanitizeKey(demokey);
        System.out.println(extractedDemoKey);

    }

    private static String sanitizeKey(String input) {
        return Pattern.compile("[#SUCCESS,]", Pattern.CASE_INSENSITIVE)
                .matcher(input)
                .replaceAll("")
                .trim();
    }
}
