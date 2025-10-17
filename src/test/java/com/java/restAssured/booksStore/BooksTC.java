package com.java.restAssured.booksStore;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class BooksTC extends Base {

    @Test(invocationCount = 5)
    public void addBooks(ITestContext context) {
        BooksPOJO payload = BooksPayload.booksPOJOpayload();

        Response response = given()
                .body(payload)
                .contentType(ContentType.JSON)
                .when()
                .post(BookRoutes.BOOKS_CREATEBOOK)
                .then()
                .log().body().extract().response();

        validateResponse(response);

        String Id = response.jsonPath().getString("ID");

        // Retrieve existing list or initialize a new one
        @SuppressWarnings("unchecked")
        List<String> bookIds = (List<String>) context.getAttribute("bookIds");
        if (bookIds == null) bookIds = new ArrayList<>();

        bookIds.add(Id); // Add new book ID
        context.setAttribute("bookIds", bookIds);
    }

    @Test(priority = 2, dependsOnMethods = "addBooks")
    void getBooks(ITestContext context) {
        System.out.println("TC 2 : getBooks");

        @SuppressWarnings("unchecked")
        List<String> bookIds =  (List<String>) context.getAttribute("bookIds");

        if (bookIds == null || bookIds.isEmpty()) {
            throw new IllegalStateException("No books found to retrieve.");
        }

        for (String bookId : bookIds) {
            System.out.println("Fetching Book ID: " + bookId);

            Response response = given()
                    .pathParam("id", bookId)
                    .contentType(ContentType.JSON)
                    .when()
                    .get(BookRoutes.BOOKS_GETBOOK)
                    .then()
                    .statusCode(200)
                    .log().body()
                    .extract().response();

            validateResponse(response);
        }
    }

    @Test(priority = 3, dependsOnMethods = "addBooks")
    void deleteBook(ITestContext context) {
        @SuppressWarnings("unchecked")
        List<String> bookIds = (List<String>) context.getAttribute("bookIds");

        if (bookIds == null || bookIds.isEmpty()) {
            throw new IllegalStateException("No books found to delete.");
        }

        for (String bookId : bookIds) {
            System.out.println("Deleting Book ID: " + bookId);

            JSONObject object = new JSONObject();
            object.put("ID", bookId);

            Response response = given().contentType(ContentType.JSON)
                    .body(object.toString())
                    .when()
                    .delete(BookRoutes.BOOKS_DELETE)
                    .then()
                    .log().body()
                    .extract().response();

            validateResponse(response);
        }
    }

    // Centralized response validation
    private void validateResponse(Response response) {
        if (response.getStatusCode() != 200) {
            throw new RuntimeException("API Error: " + response.getStatusCode() /*+ " - " + response.getBody().asString()*/);
        }
    }
}
