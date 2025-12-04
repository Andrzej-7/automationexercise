package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;
import org.example.models.Account;

public class SignUpPage extends BasePage {
    private final String nameField = "input[data-qa='signup-name']";
    private final String emailField = "input[data-qa='signup-email']";
    private final String signupBtn = "button[data-qa='signup-button']";
    private final String passwordField = "#password";
    private final String firstName = "#first_name";
    private final String lastName = "#last_name";
    private final String address1 = "#address1";
    private final String state = "#state";
    private final String city = "#city";
    private final String zipcode = "#zipcode";
    private final String mobile = "#mobile_number";
    private final String createAccountBtn = "button[data-qa='create-account']";

    public SignUpPage(Page page) {
        super(page);
    }

    public void fillFirstForm(String name, String email) {
        log.info("Filling first sign-up form: name='{}', email='{}'", name, email);
        type(nameField, name);
        type(emailField, email);
        click(signupBtn);
    }

    public void fillAccountInformation(Account acc) {
        log.info("Filling account details for user: {}", acc.getEmail());
        type(passwordField, acc.getPassword());
        type(firstName, acc.getFirstName());
        type(lastName, acc.getLastName());
        type(address1, acc.getAddress());
        type(state, acc.getState());
        type(city, acc.getCity());
        type(zipcode, acc.getZipcode());
        type(mobile, acc.getPhone());

        click(createAccountBtn);
    }

}
