package com.java.restAssured.demoTests;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class FakeStoreAPI {

@Test
    void getAllRatings(){

        baseURI ="https://fakestoreapi.com/products";

   Response response =     given()
            .contentType(ContentType.JSON)
        .when()
            .get()
        .then()
            .extract().response();
        
        List<Float> userRatings = response.jsonPath().getList("rating.rate",Float.class);

        for(float rating : userRatings){

         System.out.println(rating);
        }

       System.out.println(response.asPrettyString());

    }

}
