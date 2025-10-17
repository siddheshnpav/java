package com.java.restAssured.demoTests;

import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class reqResRegisterAPI {

    String token ;

    @Test(priority = 0)
    String registerUser(){
        baseURI = "https://reqres.in/api/";
        HashMap<String, String> map = new HashMap<>();
        map.put("email", "eve.holt@reqres.in");
        map.put("password", "pistol");
        
        Response response = given()
                                .contentType(ContentType.JSON)
                                .body(map)
                            .when()
                                .post("/register")
                            .then()
                                .extract().response();

        token = response.jsonPath().getString("token");
        System.out.println(response.asPrettyString());
        System.out.println(token);
        return token;
    }
    @Test(priority = 1)
    void registerWithoutPassword(){
        baseURI = "https://reqres.in/api/";
        HashMap<String, String> map = new HashMap<>();
        map.put("email", "eve.holt@reqres.in");

        Response response = given()
                                .contentType(ContentType.JSON)
                                .body(map)
                            .when()
                                .post("/register")
                            .then()
                                .assertThat().body("error", equalTo("Missing API key."))
                                .assertThat().body(containsString("how_to_get_one"))
                                .extract().response();

        System.out.println(response.asPrettyString());
        System.out.println("response.getStatusCode() is "+response.getStatusCode());
        System.out.println("response.statusCode() is "+response.statusCode());

        
    }

}
