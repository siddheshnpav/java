package com.java.restAssured.demoTests;

import static org.hamcrest.Matchers.*;

import java.util.List;

import org.json.JSONObject;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class AddBooks {

    @Test(dataProvider = "data")
    void addBooks(String isbn, String aisle) {

        RestAssured.baseURI = "http://216.10.245.166/";

        JSONObject jsonObject = new JSONObject();

        jsonObject.put("name", "Zats");
        jsonObject.put("isbn", isbn);
        jsonObject.put("aisle", aisle);
        jsonObject.put("author", "Aniket");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(jsonObject.toString())
                .when()
                .post("Library/Addbook.php")
                .then()
                .extract().response();

        System.out.println(response.body().asPrettyString());
        String ID = response.jsonPath().getString("ID");

        JSONObject jsonObject2 = new JSONObject();

        jsonObject2.put("ID", ID);

        Response response2 = given()
                .contentType(ContentType.TEXT)
                .body(jsonObject2.toString())
                .when()
                .delete("Library/DeleteBook.php")
                .then()
                .extract().response();

        System.out.println(response2.body().asPrettyString());
    }

    @DataProvider(name = "data")
    Object[][] dataProvider() {

        return new Object[][] { { "abda1", "24234341" }, { "dafdf", "235433115" }, { "dfdaf", "326411567" } };

    }

}
