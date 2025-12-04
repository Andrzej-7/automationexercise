package org.example.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Account {

    private String name;
    private String firstName;
    private String lastName;

    private String email;
    private String password;

    private String address;
    private String state;
    private String city;
    private String zipcode;
    private String phone;
}
