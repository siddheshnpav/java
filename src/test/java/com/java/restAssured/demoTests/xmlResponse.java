package com.java.restAssured.demoTests;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.baseURI;

public class xmlResponse {

    @Test
    void xmlResponseTest(){

        baseURI="https://mocktarget.apigee.net/xml";

      Response response =  
         given()
        .when()
            .get()
        .then()
            .extract().response();

            String city = response.xmlPath().get("root.city");
            System.out.println(city);
            System.out.println(response.xmlPath().getString("root.firstName"));
            System.out.println(response.asPrettyString());

    }
    
}
