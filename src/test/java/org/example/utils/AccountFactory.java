package org.example.utils;

import org.example.models.Account;

public class AccountFactory {

    public static Account generate() {

        String full = DataGenerator.fullName();
        String[] parts = full.split(" ");

        return Account.builder()
                .name(full)
                .firstName(parts[0])
                .lastName(parts[1])
                .email(DataGenerator.email())
                .password(DataGenerator.password())
                .address(DataGenerator.address())
                .state(DataGenerator.state())
                .city(DataGenerator.city())
                .zipcode(DataGenerator.zipcode())
                .phone(DataGenerator.phone())
                .build();
    }
}
