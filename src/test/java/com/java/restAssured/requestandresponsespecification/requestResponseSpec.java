package com.java.restAssured.requestandresponsespecification;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
public class requestResponseSpec {


RequestSpecification requestSpecification;
ResponseSpecification responseSpecification;
@BeforeClass
void setUp(){

    

    RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();

    requestSpecBuilder.setBaseUri("https://reqres.in/api/");
    requestSpecBuilder.setBasePath("users?page=2");
    requestSpecBuilder.setContentType(ContentType.JSON);

    requestSpecification =  requestSpecBuilder.build();

    ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();

    responseSpecBuilder.expectContentType(ContentType.JSON);
    responseSpecBuilder.expectStatusCode(200);
    responseSpecBuilder.expectHeader("Server", "cloudflare");
    responseSpecBuilder.expectBody("per_page",is(6));
    responseSpecBuilder.expectBody("total_pages",is(2));

    responseSpecification = responseSpecBuilder.build();


}

    @Test
    void test(){

        given()
            .spec(requestSpecification)
        .when()
            .get()
        .then()
            .spec(responseSpecification)
            .log().all();


    }
}
