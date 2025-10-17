package com.java.restAssured.demoTests;

import static io.restassured.RestAssured.*;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;

public class test1 {

    public static void main(String[] args) {
        
        baseURI = "https://reqres.in/";

    Response response =    given().when().get("api/users?page=2").then().extract().response();

    System.out.println(response.statusCode());
    System.out.println(response.asPrettyString());
    System.out.println(response.jsonPath().getString("data[0].email"));
    }

    @Test
    void getData(){

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("accountId", "6ed587db5612");

        System.out.println(jsonObject);
      //  System.out.println(jsonObject.toString());


     Response response =   given()
            .header("Authorization","4_0026ed587db56120000000000_01bcd82e_2d4c54_acct_LAD5wGMJKcSkvHQHuCP7mwSILbg=")
            .contentType(ContentType.JSON)
            .body(jsonObject.toString())
        .when()
            .post("https://api002.backblazeb2.com/b2api/v2/b2_list_buckets")
        .then()
          //  .assertThat().body("buckets[3].fileLockConfiguration.isClientAuthorizedToRead", is(true))
            .extract().response();

        System.out.println(response.body().asPrettyString());

        System.out.println(response.jsonPath().getString("buckets[3].fileLockConfiguration.isClientAuthorizedToRead"));
        System.out.println(response.jsonPath().getString("buckets[3].bucketName"));
        
    }
    
}
