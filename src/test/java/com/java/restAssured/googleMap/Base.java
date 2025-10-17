package com.java.restAssured.googleMap;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class Base {

    RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();

    RequestSpecification requestSpecification;

    @BeforeClass
    public void setup() {

        RestAssured.baseURI = GoogleMapRoutes.BASE_URL;
        requestSpecBuilder.setBaseUri(GoogleMapRoutes.BASE_URL);
        requestSpecBuilder.addQueryParam("key","qaclick123");
        requestSpecBuilder.setContentType(ContentType.JSON);

        requestSpecification = requestSpecBuilder.build();
    }

}
