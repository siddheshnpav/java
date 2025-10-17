package com.java.restAssured.googleMap;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class GoogleMapAddTC extends Base {

    String place_id = "";

    @Test(priority = 1)
    void addMap() {

        GoogleMapPOJO payload = GoogleMapPayload.googlePayload();

        Response response = given()
                .spec(requestSpecification)
                .body(payload)
                .when()
                .post(GoogleMapRoutes.ADD_MAP)
                .then()
                .extract().response();

        place_id = response.jsonPath().getString("place_id");
        System.out.println(place_id);

    }

    @Test(priority = 2)
    void getMapDetails() {

        Response response = given()
                .spec(requestSpecification)
                .queryParam("place_id", place_id)
                .when()
                .get(GoogleMapRoutes.GET_MAP)
                .then()
                .extract().response();

        System.out.println(response.asPrettyString());

    }

}
