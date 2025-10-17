package com.java.restAssured.booksStore;

import com.github.javafaker.Faker;

public class BooksPayload {

    public static BooksPOJO booksPOJOpayload() {

        Faker faker = new Faker();

        String name = faker.address().firstName();
        String isbn = faker.address().lastName();
        String aisle = String.valueOf((int) (Math.random() * 4) + 1);
        String author = faker.address().firstName();

        BooksPOJO booksPOJO = new BooksPOJO(name, isbn, aisle, author);

        return booksPOJO;

    }

}
