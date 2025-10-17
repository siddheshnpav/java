package com.java.restAssured.demoTests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.*;

public class JSONParser {

    JSONObject getJsonReponse() {

        File file = new File("./src/resourses/Secure RDP.postman_collection.json");

        FileReader fileReader;

        try {
            fileReader = new FileReader(file);
            JSONTokener jsonTokener = new JSONTokener(fileReader);

            JSONObject jsonObject = new JSONObject(jsonTokener);

            return jsonObject;
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
            return null;
        }

    }

    @Test
    void testUserDetails() {
        
        JsonPath jsonPath = new JsonPath(getJsonReponse().toString());

        String postmanid =jsonPath.getString("info._postman_id");

        assertThat(postmanid, notNullValue());
        assertThat(postmanid, containsString("ac41cf49"));
        System.out.println(jsonPath.getString("item[0].item[0].request.body.mode"));
        
    }

}
