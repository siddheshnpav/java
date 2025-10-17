package com.java.restAssured.apichaining;
import static io.restassured.RestAssured.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.response.Response;

public class CreateUser {

    static String BASE_URL="https://gorest.co.in/public/v2/users";
    static String ACCESS_TOKEN="bcec9de682b2acc890f9a26a5a634baa6c175a7be508f66d099e4b5b285d44bb";
    int userID;

@Test
    void createUser(ITestContext context){

        Faker faker = new Faker();

        String name = faker.name().fullName();
        String gender = "male";
        String email = faker.internet().emailAddress();
        String status ="active";

        JSONObject jsonObject = new JSONObject();

        jsonObject.put("name", name);
        jsonObject.put("gender", gender);
        jsonObject.put("email", email);
        jsonObject.put("status", status);

    Response response = given()
            .contentType("application/json")
            .header("Authorization","Bearer "+ACCESS_TOKEN)
            .body(jsonObject.toString())
        .when()
            .post(BASE_URL)
        .then()
            .log().body().extract().response();

            userID = response.jsonPath().getInt("id");

            context.setAttribute("userId", userID);

            System.out.println(userID);

    }

}
