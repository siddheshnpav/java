package com.java.restAssured.googleMap;

import java.util.Random;

import com.github.javafaker.Faker;

public class GoogleMapPayload {
    private static final Faker faker = new Faker();
    private static final String types[] = { "Shop Park", "Shop" };
   private static Random random = new Random();

    public static GoogleMapPOJO googlePayload() {

        LocationPOJO location = new LocationPOJO(faker.address().latitude(), faker.address().longitude());
        int accuracy = random.nextInt(100)+1;
        String name = faker.address().firstName();
        String phone_number = faker.phoneNumber().cellPhone();
        String address = faker.address().fullAddress();
        String website = faker.internet().domainName();
        String language = "English";

        return new GoogleMapPOJO(location, accuracy, name, phone_number, address, types, website, language);

    }

}
