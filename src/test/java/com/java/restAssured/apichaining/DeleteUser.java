package com.java.restAssured.apichaining;

import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class DeleteUser {

    static String BASE_URL="https://gorest.co.in/public/v2/users";
    static String ACCESS_TOKEN="bcec9de682b2acc890f9a26a5a634baa6c175a7be508f66d099e4b5b285d44bb";

    @Test(dependsOnMethods = "com.java.restAssured.apichaining.UpdateUser.updateUser")
    void deleteUser(ITestContext context){

        System.out.println("inside Delete user Test");

        given()
            .contentType(ContentType.JSON)
            .header("Authorization","Bearer "+ACCESS_TOKEN)
            .pathParam("id",context.getAttribute("userId"))
        .when()
            .delete(BASE_URL+"/{id}")
        .then()
            .statusCode(204)
            .log().status().statusCode(204);

    }
}
