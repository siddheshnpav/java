package com.java.restAssured.booksStore;

import java.io.FileNotFoundException;

import io.restassured.RestAssured;

public class Base {

    @org.testng.annotations.BeforeClass
    public void setup() throws FileNotFoundException {

    RestAssured.baseURI = BookRoutes.BASEURL;
    }

}
