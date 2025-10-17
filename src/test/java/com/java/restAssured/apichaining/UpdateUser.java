package com.java.restAssured.apichaining;
import static io.restassured.RestAssured.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.http.ContentType;
public class UpdateUser {

    static String BASE_URL="https://gorest.co.in/public/v2/users";
    static String ACCESS_TOKEN="bcec9de682b2acc890f9a26a5a634baa6c175a7be508f66d099e4b5b285d44bb";

    @Test(dependsOnMethods = "com.java.restAssured.apichaining.CreateUser.createUser")
    void updateUser(ITestContext context){

        System.out.println("from updateUserTest "+(Integer)context.getAttribute("userId"));

        Faker faker = new Faker();

        String name = faker.name().fullName();
        String email = faker.internet().emailAddress();
        String status ="active";
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("name", name);
        jsonObject.put("email", email);
        jsonObject.put("status", status);

            given()
                .contentType(ContentType.JSON)
                .header("Authorization","Bearer "+ACCESS_TOKEN)
                .pathParam("id",context.getAttribute("userId"))
                .body(jsonObject.toString())
            .when()
                .patch(BASE_URL+"/{id}")
            .then()
                .log().body();

             /*    System.out.println(jsonObject.toString());
                System.out.println(BASE_URL+"/"+(Integer)context.getAttribute("userId")); */

    }

}
