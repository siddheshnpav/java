package com.java.restAssured.demoTests;

import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
public class AuthDemos {

    @Test
    void basicAuthDemos(){

        baseURI = "https://httpbin.org/basic-auth/example_username/example_password";

      Response response=  
        given()
            .auth().basic("example_username", "example_password")
        .when()
            .get()
        .then()
            .body("authenticated",equalTo(true))
            .assertThat().body("user", is("example_username"))
            .extract().response();

        System.out.println(response.jsonPath().getBoolean("authenticated"));
        System.out.println(response.jsonPath().getString("user"));
    }

    @Test
    void premeeptiveAuthDemos(){

        baseURI = "https://httpbin.org/basic-auth/example_username/example_password";

      Response response=  
        given()
            .auth().preemptive().basic("example_username", "example_password")
        .when()
            .get()
        .then()
            .body("authenticated",equalTo(true))
            .assertThat().body("user", equalTo("example_username"))
            .extract().response();

        System.out.println(response.jsonPath().getBoolean("authenticated"));
        System.out.println(response.jsonPath().getString("user"));
    }

    @Test
    void digestAuthDemos(){

        baseURI = "https://httpbin.org/basic-auth/example_username/example_password";

      Response response=  
        given()
            .auth().digest("example_username", "example_password")
        .when()
            .get()
        .then()
            .body("authenticated",equalTo(true))
            .assertThat().body("user", equalTo("example_username"))
            .extract().response();

        System.out.println("Status code is : "+response.getStatusCode());
        System.out.println(response.jsonPath().getBoolean("authenticated"));
        System.out.println(response.jsonPath().getString("user"));

    }
    
}
