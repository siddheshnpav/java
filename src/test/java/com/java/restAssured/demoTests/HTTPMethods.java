package com.java.restAssured.demoTests;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class HTTPMethods {

    int userID;

    // @Test(alwaysRun = false)
    void getUsers() {

        baseURI = "https://reqres.in/api/";

        given()
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .body("page", equalTo(2))
                .assertThat().statusCode(200)
                .log().all();

    }

    @Test(priority = 0)
    void createUser() {
        baseURI = "https://reqres.in/api";

        HashMap<String, String> map = new HashMap<>();
        map.put("name", "Siddhesh");
        map.put("job", "Software Tester");

        Response response = given().contentType(ContentType.JSON)
                .body(map)
                .when()
                .post("/users")
                .then()
                .assertThat().statusCode(201)
                .assertThat().body("name", equalTo("Siddhesh"))
                .contentType(ContentType.JSON)
                .extract().response();

        System.out.println(response.getBody().asPrettyString());
        userID = response.jsonPath().getInt("id");
        System.out.println(userID);
    }

    @Test(priority = 1, dependsOnMethods = { "createUser" })
    void updateUser() {
        baseURI = "https://reqres.in/api";
        HashMap<String, String> map = new HashMap<>();
        map.put("name", "Shreenidhi");
        map.put("job", "Software developer");
        Response response = given().contentType(ContentType.JSON)
                .body(map)
                .when()
                .put("/users/" + userID)
                .then()
                .assertThat().body(containsString("updatedAt"))
                .extract().response();

        String updatedDate = response.jsonPath().getString("updatedAt");
        System.out.println(updatedDate);
        System.out.println(response.getContentType());
        System.out.println(response.getHeader("Content-Encoding"));
       //System.out.println(response.getHeaders());
    }

    @Test(priority = 2)
    void patchUser() {
        baseURI = "https://reqres.in/api";
        HashMap<String, String> map = new HashMap<>();

        map.put("job", "Software Test Engineer");

        Response response = given()
                                .contentType(ContentType.JSON)
                                .body(map)
                            .when()
                                .patch("/users/"+userID)
                            .then()
                                .statusCode(200)
                                .extract().response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority = 3)
    void deleteUser(){
        baseURI = "https://reqres.in/api";

        Response response = given()
                            .when()
                                .delete("/users/"+userID)
                            .then()
                                .statusCode(204)
                                .extract().response();

        System.out.println(response.asPrettyString());
        System.out.println(response.statusCode());
    

    }

}
