package org.example.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentCard {
    private String name;
    private String number;
    private String cvc;
    private String month;
    private String year;
}
