package org.example.utils;

import com.github.javafaker.Faker;

public class DataGenerator {

    private static final Faker faker = new Faker();

    public static String fullName() {
        return faker.name().fullName();
    }

    public static String email() {
        return faker.internet().emailAddress();
    }

    public static String password() {
        return faker.internet().password();
    }

    public static String address() {
        return faker.address().streetAddress();
    }

    public static String city() {
        return faker.address().city();
    }

    public static String state() {
        return faker.address().state();
    }

    public static String zipcode() {
        return faker.address().zipCode();
    }

    public static String phone() {
        return faker.phoneNumber().cellPhone();
    }
}
